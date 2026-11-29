package com.wscicloud.service.referentiel_metier.domain.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpPosteDto;
import com.wscicloud.service.referentiel_metier.domain.entities.RefmBtpPoste;

@Mapper(componentModel = "spring")
public interface RefmBtpPosteMapper {

    RefmBtpPosteDto modeleToDto(final RefmBtpPoste source);

    List<RefmBtpPosteDto> modeleToDto(final List<RefmBtpPoste> sources);

    RefmBtpPoste dtoToModele(final RefmBtpPosteDto dto);

    List<RefmBtpPoste> dtoToModele(final List<RefmBtpPosteDto> dtos);
}
