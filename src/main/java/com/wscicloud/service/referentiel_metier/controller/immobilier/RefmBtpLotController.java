package com.wscicloud.service.referentiel_metier.controller.immobilier;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpLotDto;
import com.wscicloud.service.referentiel_metier.service.RefmBtpLotService;

import lombok.Getter;
import lombok.Setter;

@RestController
@RequestMapping("/referentiel-metier/btp-lot")
@Setter
@Getter
public class RefmBtpLotController {

    @Autowired
    private RefmBtpLotService lotService;

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RefmBtpLotDto>> getAll() {
        return ResponseEntity.ok(lotService.findAll());
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpLotDto> create(@RequestBody RefmBtpLotDto lot) {
        return ResponseEntity.ok(lotService.create(lot));
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RefmBtpLotDto> update(@RequestBody RefmBtpLotDto lot) {
        return ResponseEntity.ok(lotService.update(lot));
    }

    @DeleteMapping("/{lotId}")
    public ResponseEntity<Object> delete(@PathVariable("lotId") Long lotId) {
        lotService.removeById(lotId);
        return ResponseEntity.noContent().build();
    }
}
