package com.hpaez.api.inventario.business.services;

import java.util.List;
import java.util.Optional;
import com.hpaez.api.inventario.business.entity.ProductoEntity;

public interface ProductoService {

	Optional<ProductoEntity> findById(Integer id) throws ServiceException;
	List<ProductoEntity> findAll() throws ServiceException;
	ProductoEntity save( ProductoEntity productoEntity) throws ServiceException;
	ProductoEntity update(Integer id, ProductoEntity productoEntity) throws ServiceException;
	void delete(Integer id) throws ServiceException;
}
