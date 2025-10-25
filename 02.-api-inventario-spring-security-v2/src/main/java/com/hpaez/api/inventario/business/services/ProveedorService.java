package com.hpaez.api.inventario.business.services;

import java.util.List;
import java.util.Optional;
import com.hpaez.api.inventario.business.entity.ProveedorEntity;

public interface ProveedorService {
	Optional<ProveedorEntity> findById(Integer id) throws ServiceException;
	List<ProveedorEntity> findAll() throws ServiceException;
	ProveedorEntity save( ProveedorEntity proveedorEntity) throws ServiceException;
	ProveedorEntity update(Integer id, ProveedorEntity proveedorEntity) throws ServiceException;
	void delete(Integer id) throws ServiceException;
}
