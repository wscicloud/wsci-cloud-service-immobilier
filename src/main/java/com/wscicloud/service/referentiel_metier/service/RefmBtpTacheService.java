package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpTacheDto;

public interface RefmBtpTacheService {
    RefmBtpTacheDto create(RefmBtpTacheDto dto);

    RefmBtpTacheDto update(RefmBtpTacheDto dto);

    RefmBtpTacheDto findById(Long id);

    void removeById(Long id);

    List<RefmBtpTacheDto> findAll();

    List<RefmBtpTacheDto> findByPosteId(Long posteId);
}
