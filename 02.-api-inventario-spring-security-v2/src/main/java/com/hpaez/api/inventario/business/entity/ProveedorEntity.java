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
@Table(name = "PROVEEDOR")
@Entity(name = "ProveedorEntity")
public class ProveedorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//@Column(name = "ID_PROVEEDOR",nullable = false, length = 4)
	private Integer id;

	@Column(name = "NOMBRE_PROVEEDOR",nullable = false, length = 4000)
	private String nombreProveedor;

	@Column(name = "CONTACTO",nullable = false, length = 4000)
	private String contacto;
	
	@Column(name = "ESTADO",nullable = false, length = 1)
    private String estado;
}
