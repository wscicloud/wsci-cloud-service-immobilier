package com.wscicloud.service.referentiel_metier.controller.immobilier;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpSousTacheDto;
import com.wscicloud.service.referentiel_metier.service.RefmBtpSousTacheService;

import lombok.Getter;
import lombok.Setter;

@RestController
@RequestMapping("/referentiel-metier/btp-sous-tache")
@Setter
@Getter
public class RefmBtpSousTacheController {

    @Autowired
    private RefmBtpSousTacheService sousTacheService;

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RefmBtpSousTacheDto>> getAll() {
        return ResponseEntity.ok(sousTacheService.findAll());
    }

    @GetMapping(value = "/tache/{tacheId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RefmBtpSousTacheDto>> getByTache(@PathVariable("tacheId") Long tacheId) {
        return ResponseEntity.ok(sousTacheService.findByTacheId(tacheId));
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpSousTacheDto> create(@RequestBody RefmBtpSousTacheDto sousTache) {
        return ResponseEntity.ok(sousTacheService.create(sousTache));
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpSousTacheDto> update(@RequestBody RefmBtpSousTacheDto sousTache) {
        return ResponseEntity.ok(sousTacheService.update(sousTache));
    }

    @DeleteMapping("/{sousTacheId}")
    public ResponseEntity<Object> delete(@PathVariable("sousTacheId") Long sousTacheId) {
        sousTacheService.removeById(sousTacheId);
        return ResponseEntity.noContent().build();
    }
}
