package com.wscicloud.service.immobilier.service;

import java.util.List;

import com.wscicloud.service.immobilier.domain.dto.PersonneDto;

public interface SysPersonneService {

    PersonneDto creer(PersonneDto dto);

    PersonneDto modifier(PersonneDto dto);

    PersonneDto lire(Long id);

    List<PersonneDto> lister(Long societeId);

    List<PersonneDto> rechercher(Long societeId, String q);

    void supprimer(Long id);
}
