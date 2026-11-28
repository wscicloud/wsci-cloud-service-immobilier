package com.wscicloud.service.immobilier.domain.entities;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Table partagee sys_personne. */
@Entity
@Setter
@Getter
@NoArgsConstructor
@Table(name = "sys_personne", schema = "parametres")
@EqualsAndHashCode(of = "id")
public class SysPersonne implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(
            name = "gen_sys_personne",
            schema = "parametres",
            sequenceName = "seq_sys_personne",
            initialValue = 1,
            allocationSize = 1)
    @GeneratedValue(generator = "gen_sys_personne")
    private Long id;

    @Column(name = "societe_id")
    private Long societeId;

    @Column(name = "societe_general_id", nullable = false)
    private Long societeGeneralId;

    private String login;

    private String nom;

    private String prenoms;

    private String libelle;

    private String telephone;

    @Column(name = "telephone_sms")
    private String telephoneSms;

    @Column(name = "email")
    private String email;

    @Column(name = "type_id")
    private Long typeId;

    @Column(name = "type_libelle")
    private String typeLibelle;

    @Column(name = "type_valeur")
    private String typeValeur;
}
