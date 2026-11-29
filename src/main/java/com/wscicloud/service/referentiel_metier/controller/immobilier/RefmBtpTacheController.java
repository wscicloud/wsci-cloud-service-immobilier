package com.wscicloud.service.referentiel_metier.controller.immobilier;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpTacheDto;
import com.wscicloud.service.referentiel_metier.service.RefmBtpTacheService;

import lombok.Getter;
import lombok.Setter;

@RestController
@RequestMapping("/referentiel-metier/btp-tache")
@Setter
@Getter
public class RefmBtpTacheController {

    @Autowired
    private RefmBtpTacheService tacheService;

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RefmBtpTacheDto>> getAll() {
        return ResponseEntity.ok(tacheService.findAll());
    }

    @GetMapping(value = "/poste/{posteId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RefmBtpTacheDto>> getByPoste(@PathVariable("posteId") Long posteId) {
        return ResponseEntity.ok(tacheService.findByPosteId(posteId));
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpTacheDto> create(@RequestBody RefmBtpTacheDto tache) {
        return ResponseEntity.ok(tacheService.create(tache));
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpTacheDto> update(@RequestBody RefmBtpTacheDto tache) {
        return ResponseEntity.ok(tacheService.update(tache));
    }

    @DeleteMapping("/{tacheId}")
    public ResponseEntity<Object> delete(@PathVariable("tacheId") Long tacheId) {
        tacheService.removeById(tacheId);
        return ResponseEntity.noContent().build();
    }
}
