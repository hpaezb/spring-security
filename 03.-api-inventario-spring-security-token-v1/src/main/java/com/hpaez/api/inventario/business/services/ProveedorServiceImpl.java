package com.hpaez.api.inventario.business.services;

import java.util.List;
import java.util.Optional;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hpaez.api.inventario.business.entity.ProveedorEntity;
import com.hpaez.api.inventario.business.repository.ProveedorRepository;

@Service
public class ProveedorServiceImpl implements ProveedorService{

	private final ProveedorRepository proveedorRepository;
	
	public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
		this.proveedorRepository = proveedorRepository;
	}

	@Override
	public Optional<ProveedorEntity> findById(Integer id) throws ServiceException {
		try {
			return this.proveedorRepository.findById(id);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@Override
	public List<ProveedorEntity> findAll() throws ServiceException {
		try {
			return this.proveedorRepository.findByNombreProveedor("%");
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasAnyRole('ADMIN','SUPER')")
	@Override
	public ProveedorEntity save(ProveedorEntity proveedorEntity) throws ServiceException {
		try {
			proveedorEntity.setEstado("1");
			return this.proveedorRepository.save(proveedorEntity);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasAnyRole('ADMIN','SUPER')")
	@Override
	public ProveedorEntity update(Integer id, ProveedorEntity proveedorEntity) throws ServiceException {
		try {
			Optional<ProveedorEntity> optProveedorEntity = proveedorRepository.findById(id);

			if (optProveedorEntity.isPresent()) {
				ProveedorEntity oProveedorEntity = optProveedorEntity.get();
				oProveedorEntity.setId(id);
				oProveedorEntity.setNombreProveedor(proveedorEntity.getNombreProveedor());
				oProveedorEntity.setContacto(proveedorEntity.getContacto());

				return this.proveedorRepository.save(oProveedorEntity);
			}

			return this.proveedorRepository.save(proveedorEntity);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasRole('ADMIN')")
	@Transactional
	@Override
	public void delete(Integer id) throws ServiceException {
		try {
			Optional<ProveedorEntity> optProveedorEntity = proveedorRepository.findById(id);

			if (optProveedorEntity.isEmpty()) {
				throw new ServiceException(String.format("No existe proveedor con el id %s", id));
			}
			proveedorRepository.updateEstado(id);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}
}
