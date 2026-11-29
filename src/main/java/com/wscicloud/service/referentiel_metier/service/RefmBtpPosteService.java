package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpPosteDto;

public interface RefmBtpPosteService {
    RefmBtpPosteDto create(RefmBtpPosteDto dto);

    RefmBtpPosteDto update(RefmBtpPosteDto dto);

    RefmBtpPosteDto findById(Long id);

    void removeById(Long id);

    List<RefmBtpPosteDto> findAll();

    List<RefmBtpPosteDto> findByLotId(Long lotId);
}
