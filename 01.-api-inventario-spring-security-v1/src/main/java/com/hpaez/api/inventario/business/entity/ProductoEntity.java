package com.hpaez.api.inventario.business.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "PRODUCTO") // DB
@Entity(name = "ProductoEntity") //Java
public class ProductoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Column(name = "ID_PRODUCTO",nullable = false, length = 4)
	private Integer id;
    
	@Column(name = "DESCRIPCION",nullable = false, length = 4000)
    private String descripcion;

	@Column(name = "PRECIO",nullable = false)
    private Double precio;
	
	@Column(name = "EXISTENCIA",nullable = false, length = 3)
    private Integer existencia;
	
	
	@Column(name = "ESTADO",nullable = false, length = 1)
    private String estado;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JsonIgnoreProperties( {"hibernateLazyInitializer", "handler"})
	private CategoriaEntity categoria;


	@ManyToOne(fetch = FetchType.LAZY)
	@JsonIgnoreProperties( {"hibernateLazyInitializer", "handler"})
	private ProveedorEntity proveedor;	
}
