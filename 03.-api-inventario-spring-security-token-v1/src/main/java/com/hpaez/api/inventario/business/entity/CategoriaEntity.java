package com.hpaez.api.inventario.business.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "CATEGORIA")
@Entity(name = "CategoriaEntity")
public class CategoriaEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//@Column(name = "ID_CATEGORIA",nullable = false, length = 4)
	private Integer id;

	@Column(name = "NOMBRE_CATEGORIA",nullable = false, length = 4000)
	private String nombreCategoria;

	@Column(name = "DESCRIPCION",nullable = false, length = 4000)
    private String descripcion;
	
	@Column(name = "ESTADO",nullable = false, length = 1)
    private String estado;
}
