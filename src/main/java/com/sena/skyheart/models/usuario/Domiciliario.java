
package com.sena.skyheart.models.usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import lombok.SuperBuilder;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "domiciliarios")
@PrimaryKeyJoinColumn(name = "domiciliario_id")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Domiciliario extends Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "domiciliario_id")
    private Long id_domi;


    @Column(name = "zona_entrega", nullable = false, length = 100)
    private String zonaEntrega;

    @Column(name = "telefono", nullable = false, length = 20)
    private String telefono;
}
