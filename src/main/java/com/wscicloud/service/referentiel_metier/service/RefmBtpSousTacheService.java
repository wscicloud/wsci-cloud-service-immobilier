package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpSousTacheDto;

public interface RefmBtpSousTacheService {
    RefmBtpSousTacheDto create(RefmBtpSousTacheDto dto);

    RefmBtpSousTacheDto update(RefmBtpSousTacheDto dto);

    RefmBtpSousTacheDto findById(Long id);

    void removeById(Long id);

    List<RefmBtpSousTacheDto> findAll();

    List<RefmBtpSousTacheDto> findByTacheId(Long tacheId);
}
