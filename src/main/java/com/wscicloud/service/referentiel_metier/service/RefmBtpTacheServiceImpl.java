package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpTacheDto;
import com.wscicloud.service.referentiel_metier.domain.entities.RefmBtpTache;
import com.wscicloud.service.referentiel_metier.domain.mapper.RefmBtpTacheMapper;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpPosteRepository;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpTacheRepository;

@Service
@Transactional
public class RefmBtpTacheServiceImpl implements RefmBtpTacheService {

    @Autowired
    private RefmBtpTacheRepository tacheRepository;

    @Autowired
    private RefmBtpPosteRepository posteRepository;

    @Autowired
    private RefmBtpTacheMapper tacheMapper;

    @Override
    public RefmBtpTacheDto create(RefmBtpTacheDto dto) {
        verifierPoste(dto);
        RefmBtpTache tache = tacheMapper.dtoToModele(dto);
        tache.setId(null);
        return tacheMapper.modeleToDto(tacheRepository.saveAndFlush(tache));
    }

    @Override
    public RefmBtpTacheDto update(RefmBtpTacheDto dto) {
        if (dto.getId() == null || !tacheRepository.existsById(dto.getId())) {
            throw new IllegalArgumentException("Tache introuvable : " + dto.getId());
        }
        verifierPoste(dto);
        return tacheMapper.modeleToDto(tacheRepository.saveAndFlush(tacheMapper.dtoToModele(dto)));
    }

    @Override
    @Transactional(readOnly = true)
    public RefmBtpTacheDto findById(Long id) {
        return tacheRepository.findById(id).map(tacheMapper::modeleToDto).orElse(null);
    }

    @Override
    public void removeById(Long id) {
        tacheRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RefmBtpTacheDto> findAll() {
        return tacheMapper.modeleToDto(tacheRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RefmBtpTacheDto> findByPosteId(Long posteId) {
        return tacheMapper.modeleToDto(tacheRepository.findByPosteIdOrderByIdAsc(posteId));
    }

    private void verifierPoste(RefmBtpTacheDto dto) {
        if (dto.getPosteId() == null || !posteRepository.existsById(dto.getPosteId())) {
            throw new IllegalArgumentException("Poste introuvable : " + dto.getPosteId());
        }
    }
}
