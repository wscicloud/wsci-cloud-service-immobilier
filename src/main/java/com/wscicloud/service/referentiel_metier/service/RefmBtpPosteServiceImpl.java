package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpPosteDto;
import com.wscicloud.service.referentiel_metier.domain.entities.RefmBtpPoste;
import com.wscicloud.service.referentiel_metier.domain.mapper.RefmBtpPosteMapper;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpLotRepository;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpPosteRepository;

@Service
@Transactional
public class RefmBtpPosteServiceImpl implements RefmBtpPosteService {

    @Autowired
    private RefmBtpPosteRepository posteRepository;

    @Autowired
    private RefmBtpLotRepository lotRepository;

    @Autowired
    private RefmBtpPosteMapper posteMapper;

    @Override
    public RefmBtpPosteDto create(RefmBtpPosteDto dto) {
        verifierLot(dto);
        RefmBtpPoste poste = posteMapper.dtoToModele(dto);
        poste.setId(null);
        return posteMapper.modeleToDto(posteRepository.saveAndFlush(poste));
    }

    @Override
    public RefmBtpPosteDto update(RefmBtpPosteDto dto) {
        if (dto.getId() == null || !posteRepository.existsById(dto.getId())) {
            throw new IllegalArgumentException("Poste introuvable : " + dto.getId());
        }
        verifierLot(dto);
        return posteMapper.modeleToDto(posteRepository.saveAndFlush(posteMapper.dtoToModele(dto)));
    }

    @Override
    @Transactional(readOnly = true)
    public RefmBtpPosteDto findById(Long id) {
        return posteRepository.findById(id).map(posteMapper::modeleToDto).orElse(null);
    }

    @Override
    public void removeById(Long id) {
        posteRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RefmBtpPosteDto> findAll() {
        return posteMapper.modeleToDto(posteRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RefmBtpPosteDto> findByLotId(Long lotId) {
        return posteMapper.modeleToDto(posteRepository.findByLotIdOrderByIdAsc(lotId));
    }

    private void verifierLot(RefmBtpPosteDto dto) {
        if (dto.getLotId() == null || !lotRepository.existsById(dto.getLotId())) {
            throw new IllegalArgumentException("Lot introuvable : " + dto.getLotId());
        }
    }
}
