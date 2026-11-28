package com.wscicloud.service.immobilier.domain.dto;

import java.io.Serializable;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class PersonneDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long societeId;
    private Long societeGeneralId;

    private String login;

    @NotBlank private String nom;

    private String prenoms;

    private String libelle;

    private String telephone;
    private String telephoneSms;

    @Email private String email;

    private Long typeId;
    private String typeLibelle;
    private String typeValeur;
}
