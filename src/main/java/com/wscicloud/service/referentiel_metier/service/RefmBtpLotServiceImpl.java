package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpLotDto;
import com.wscicloud.service.referentiel_metier.domain.entities.RefmBtpLot;
import com.wscicloud.service.referentiel_metier.domain.mapper.RefmBtpLotMapper;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpLotRepository;

@Service
@Transactional
public class RefmBtpLotServiceImpl implements RefmBtpLotService {

    @Autowired
    private RefmBtpLotRepository lotRepository;

    @Autowired
    private RefmBtpLotMapper lotMapper;

    @Override
    public RefmBtpLotDto create(RefmBtpLotDto dto) {
        RefmBtpLot lot = lotMapper.dtoToModele(dto);
        lot.setId(null);
        return lotMapper.modeleToDto(lotRepository.saveAndFlush(lot));
    }

    @Override
    public RefmBtpLotDto update(RefmBtpLotDto dto) {
        if (dto.getId() == null || !lotRepository.existsById(dto.getId())) {
            throw new IllegalArgumentException("Lot introuvable : " + dto.getId());
        }
        return lotMapper.modeleToDto(lotRepository.saveAndFlush(lotMapper.dtoToModele(dto)));
    }

    @Override
    @Transactional(readOnly = true)
    public RefmBtpLotDto findById(Long id) {
        return lotRepository.findById(id).map(lotMapper::modeleToDto).orElse(null);
    }

    @Override
    public void removeById(Long id) {
        lotRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RefmBtpLotDto> findAll() {
        return lotMapper.modeleToDto(lotRepository.findAllByOrderByIdAsc());
    }
}
