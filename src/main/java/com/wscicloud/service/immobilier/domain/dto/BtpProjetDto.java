package com.wscicloud.service.immobilier.domain.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class BtpProjetDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long societeId;
    private Long societeGeneralId;

    @NotBlank private String codeProjet;

    @NotBlank private String nomProjet;

    private Long clientId;
    private String clientLogin;

    @NotBlank private String clientNom;

    private String clientPrenoms;
    private String clientTelephone;
    private String clientEmail;

    private Long clientTypeId;
    private String clientTypeLibelle;
    private String clientTypeValeur;

    private String localisation;

    private LocalDate dateDebut;

    private LocalDate dateFinPrevue;

    private LocalDate dateFinReelle;

    private BigDecimal budgetPrevuHt;

    private BigDecimal budgetPrevuTtc;

    private BigDecimal budgetReelHt;

    private BigDecimal budgetReelTtc;

    private BigDecimal margePrevuTtc;

    private BigDecimal margeReelTtc;

    private Long deviseId;

    private String deviseLibelle;

    private Long statutId;

    private String statutValeur;

    private String statutLibelle;

    private OffsetDateTime creeLe;
}
