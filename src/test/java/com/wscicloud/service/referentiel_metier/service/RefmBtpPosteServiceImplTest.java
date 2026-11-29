package com.wscicloud.service.referentiel_metier.service;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wscicloud.service.referentiel_metier.domain.dto.RefmBtpPosteDto;
import com.wscicloud.service.referentiel_metier.domain.entities.RefmBtpPoste;
import com.wscicloud.service.referentiel_metier.domain.mapper.RefmBtpPosteMapper;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpLotRepository;
import com.wscicloud.service.referentiel_metier.domain.repository.RefmBtpPosteRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RefmBtpPosteServiceImplTest {

    @Mock
    private RefmBtpPosteRepository posteRepository;

    @Mock
    private RefmBtpLotRepository lotRepository;

    @Spy
    private RefmBtpPosteMapper posteMapper = Mappers.getMapper(RefmBtpPosteMapper.class);

    @InjectMocks
    private RefmBtpPosteServiceImpl service;

    private static RefmBtpPosteDto dto(Long id, Long lotId) {
        RefmBtpPosteDto d = new RefmBtpPosteDto();
        d.setId(id);
        d.setLotId(lotId);
        d.setCode("P1");
        d.setLibelle("Fondations");
        return d;
    }

    @Test
    void create_refuse_un_lot_inexistant() {
        when(lotRepository.existsById(9L)).thenReturn(false);

        assertThatThrownBy(() -> service.create(dto(null, 9L)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Lot introuvable");
        verify(posteRepository, never()).saveAndFlush(any());
    }

    @Test
    void create_ignore_l_id_fourni_et_enregistre_le_poste() {
        when(lotRepository.existsById(1L)).thenReturn(true);
        when(posteRepository.saveAndFlush(any(RefmBtpPoste.class))).thenAnswer(i -> {
            RefmBtpPoste p = i.getArgument(0);
            assertThat(p.getId()).isNull();
            p.setId(42L);
            return p;
        });

        RefmBtpPosteDto res = service.create(dto(99L, 1L));

        assertThat(res.getId()).isEqualTo(42L);
        assertThat(res.getCode()).isEqualTo("P1");
    }

    @Test
    void update_refuse_un_poste_inexistant() {
        when(posteRepository.existsById(5L)).thenReturn(false);

        assertThatThrownBy(() -> service.update(dto(5L, 1L)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Poste introuvable");
    }

    @Test
    void update_enregistre_le_poste_existant() {
        when(posteRepository.existsById(5L)).thenReturn(true);
        when(lotRepository.existsById(1L)).thenReturn(true);
        when(posteRepository.saveAndFlush(any(RefmBtpPoste.class))).thenAnswer(i -> i.getArgument(0));

        RefmBtpPosteDto res = service.update(dto(5L, 1L));

        assertThat(res.getId()).isEqualTo(5L);
    }

    @Test
    void findByLotId_retourne_les_postes_du_lot() {
        RefmBtpPoste p = new RefmBtpPoste();
        p.setId(3L);
        p.setLotId(1L);
        when(posteRepository.findByLotIdOrderByIdAsc(1L)).thenReturn(List.of(p));

        assertThat(service.findByLotId(1L)).extracting(RefmBtpPosteDto::getId).containsExactly(3L);
    }

    @Test
    void findById_inconnu_retourne_null() {
        when(posteRepository.findById(8L)).thenReturn(java.util.Optional.empty());

        assertThat(service.findById(8L)).isNull();
    }

    @Test
    void removeById_delegue_au_repository() {
        service.removeById(4L);

        verify(posteRepository).deleteById(4L);
    }
}
