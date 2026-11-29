package com.wscicloud.service.referentiel_metier.controller.immobilier;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpPosteDto;
import com.wscicloud.service.referentiel_metier.service.RefmBtpPosteService;

import lombok.Getter;
import lombok.Setter;

@RestController
@RequestMapping("/referentiel-metier/btp-poste")
@Setter
@Getter
public class RefmBtpPosteController {

    @Autowired
    private RefmBtpPosteService posteService;

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RefmBtpPosteDto>> getAll() {
        return ResponseEntity.ok(posteService.findAll());
    }

    @GetMapping(value = "/lot/{lotId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RefmBtpPosteDto>> getByLot(@PathVariable("lotId") Long lotId) {
        return ResponseEntity.ok(posteService.findByLotId(lotId));
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpPosteDto> create(@RequestBody RefmBtpPosteDto poste) {
        return ResponseEntity.ok(posteService.create(poste));
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpPosteDto> update(@RequestBody RefmBtpPosteDto poste) {
        return ResponseEntity.ok(posteService.update(poste));
    }

    @DeleteMapping("/{posteId}")
    public ResponseEntity<Object> delete(@PathVariable("posteId") Long posteId) {
        posteService.removeById(posteId);
        return ResponseEntity.noContent().build();
    }
}
