
package com.sena.skyheart.models.usuarios;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "bodega")
@PrimaryKeyJoinColumn(name = "bodega_id")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Bodega extends Usuario {

}
