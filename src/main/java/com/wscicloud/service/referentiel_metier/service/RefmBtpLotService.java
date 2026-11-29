package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpLotDto;

public interface RefmBtpLotService {
    RefmBtpLotDto create(RefmBtpLotDto dto);

    RefmBtpLotDto update(RefmBtpLotDto dto);

    RefmBtpLotDto findById(Long id);

    void removeById(Long id);

    List<RefmBtpLotDto> findAll();
}
