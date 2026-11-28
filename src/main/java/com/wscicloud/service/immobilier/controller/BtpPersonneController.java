package com.wscicloud.service.immobilier.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wscicloud.service.immobilier.domain.dto.PersonneDto;
import com.wscicloud.service.immobilier.service.SysPersonneService;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;

@RestController
@RequestMapping("btp/personne")
@Setter
@Getter
public class BtpPersonneController {

    @Autowired
    private SysPersonneService personneService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PersonneDto> creer(@Valid @RequestBody PersonneDto dto) {
        return ResponseEntity.ok(personneService.creer(dto));
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PersonneDto> modifier(@Valid @RequestBody PersonneDto dto) {
        return ResponseEntity.ok(personneService.modifier(dto));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PersonneDto> lire(@PathVariable Long id) {
        return ResponseEntity.ok(personneService.lire(id));
    }

    @GetMapping(value = "/all/{societeId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> lister(@PathVariable Long societeId) {
        return ResponseEntity.ok(personneService.lister(societeId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        personneService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    /** Recherche par nom, prenoms ou login dans les personnes de la societe. */
    @GetMapping(value = "/search/{societeId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> rechercher(@PathVariable Long societeId, @RequestParam(required = false) String q) {
        return ResponseEntity.ok(personneService.rechercher(societeId, q));
    }
}
