package com.wscicloud.service.immobilier.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.wscicloud.service.immobilier.domain.dto.PersonneDto;
import com.wscicloud.service.immobilier.domain.entities.SysPersonne;
import com.wscicloud.service.immobilier.domain.mapper.SysPersonneMapper;
import com.wscicloud.service.immobilier.domain.repository.SysPersonneRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Transactional
@Service
@Slf4j
public class SysPersonneServiceImpl implements SysPersonneService {

    static final int MAX_RESULTATS = 20;

    @Autowired
    private SysPersonneRepository personneRepository;

    @Autowired
    private SysPersonneMapper personneMapper;

    @Override
    public PersonneDto creer(PersonneDto dto) {
        if (dto.getSocieteId() == null) {
            throw new IllegalArgumentException("La societe est obligatoire");
        }
        SysPersonne personne = personneMapper.dtoToModele(dto);
        personne.setId(null);
        personne.setLibelle(libelle(personne));
        return personneMapper.modeleToDto(personneRepository.save(personne));
    }

    @Override
    public PersonneDto modifier(PersonneDto dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("L'identifiant de la personne est obligatoire");
        }
        SysPersonne personne = trouver(dto.getId());
        personne.setNom(dto.getNom());
        personne.setPrenoms(dto.getPrenoms());
        personne.setTelephone(dto.getTelephone());
        personne.setTelephoneSms(dto.getTelephone());
        personne.setEmail(dto.getEmail());
        personne.setLibelle(libelle(personne));
        personne.setTypeId(dto.getTypeId());
        personne.setTypeLibelle(dto.getTypeLibelle());
        personne.setTypeValeur(dto.getTypeValeur());
        personne.setSocieteId(dto.getSocieteId());
        personne.setSocieteGeneralId(dto.getSocieteGeneralId());
        return personneMapper.modeleToDto(personneRepository.save(personne));
    }

    @Override
    public PersonneDto lire(Long id) {
        return personneMapper.modeleToDto(trouver(id));
    }

    @Override
    public List<PersonneDto> lister(Long societeId) {
        return personneMapper.modeleToDto(personneRepository.findAllBySocieteIdOrderByNomAscPrenomsAsc(societeId));
    }

    @Override
    public void supprimer(Long id) {
        personneRepository.delete(trouver(id));
    }

    private SysPersonne trouver(Long id) {
        return personneRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Personne introuvable : " + id));
    }

    private static String libelle(SysPersonne p) {
        String prenoms = p.getPrenoms() == null ? "" : " " + p.getPrenoms().trim();
        return (p.getNom() == null ? "" : p.getNom().trim()) + prenoms;
    }

    @Override
    public List<PersonneDto> rechercher(Long societeId, String q) {
        String recherche = q == null ? "" : q.trim();
        return personneMapper.modeleToDto(
                personneRepository.rechercher(societeId, recherche, PageRequest.of(0, MAX_RESULTATS)));
    }
}
