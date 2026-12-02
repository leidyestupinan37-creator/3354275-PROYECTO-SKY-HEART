package com.sena.skyheart.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "departamentos")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Departamento {

    @Id
    @Column(name = "codigo", length = 2)

    private String id_codi;

    @Column(name = "codigo", length = 2, insertable = false, updatable = false)

    private String codigo;


    @Column(name = "nombre", nullable = false, length = 80)
    private String nombre;

    public static Departamento crear() {
        return new Departamento();
    }
}