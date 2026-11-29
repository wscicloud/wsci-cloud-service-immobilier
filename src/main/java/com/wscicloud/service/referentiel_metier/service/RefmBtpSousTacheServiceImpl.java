package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpSousTacheDto;
import com.wscicloud.service.referentiel_metier.domain.entities.RefmBtpSousTache;
import com.wscicloud.service.referentiel_metier.domain.mapper.RefmBtpSousTacheMapper;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpSousTacheRepository;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpTacheRepository;

@Service
@Transactional
public class RefmBtpSousTacheServiceImpl implements RefmBtpSousTacheService {

    @Autowired
    private RefmBtpSousTacheRepository sousTacheRepository;

    @Autowired
    private RefmBtpTacheRepository tacheRepository;

    @Autowired
    private RefmBtpSousTacheMapper sousTacheMapper;

    @Override
    public RefmBtpSousTacheDto create(RefmBtpSousTacheDto dto) {
        verifierTache(dto);
        RefmBtpSousTache sousTache = sousTacheMapper.dtoToModele(dto);
        sousTache.setId(null);
        return sousTacheMapper.modeleToDto(sousTacheRepository.saveAndFlush(sousTache));
    }

    @Override
    public RefmBtpSousTacheDto update(RefmBtpSousTacheDto dto) {
        if (dto.getId() == null || !sousTacheRepository.existsById(dto.getId())) {
            throw new IllegalArgumentException("Sous-tache introuvable : " + dto.getId());
        }
        verifierTache(dto);
        return sousTacheMapper.modeleToDto(sousTacheRepository.saveAndFlush(sousTacheMapper.dtoToModele(dto)));
    }

    @Override
    @Transactional(readOnly = true)
    public RefmBtpSousTacheDto findById(Long id) {
        return sousTacheRepository
                .findById(id)
                .map(sousTacheMapper::modeleToDto)
                .orElse(null);
    }

    @Override
    public void removeById(Long id) {
        sousTacheRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RefmBtpSousTacheDto> findAll() {
        return sousTacheMapper.modeleToDto(sousTacheRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RefmBtpSousTacheDto> findByTacheId(Long tacheId) {
        return sousTacheMapper.modeleToDto(sousTacheRepository.findByTacheIdOrderByIdAsc(tacheId));
    }

    private void verifierTache(RefmBtpSousTacheDto dto) {
        if (dto.getTacheId() == null || !tacheRepository.existsById(dto.getTacheId())) {
            throw new IllegalArgumentException("Tache introuvable : " + dto.getTacheId());
        }
    }
}
