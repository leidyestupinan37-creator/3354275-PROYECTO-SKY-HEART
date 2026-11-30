
package com.sena.skyheart.models.usuario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "bodega")
@Getter
@Setter
@AllArgsConstructor

@PrimaryKeyJoinColumn(name = "bodega_id")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Bodega extends Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bodega_id")
    private Long bodega;


}
