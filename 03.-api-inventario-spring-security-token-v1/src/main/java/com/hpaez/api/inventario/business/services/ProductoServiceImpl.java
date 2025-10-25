package com.hpaez.api.inventario.business.services;

import java.util.List;
import java.util.Optional;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hpaez.api.inventario.business.entity.ProductoEntity;
import com.hpaez.api.inventario.business.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService{

	private final ProductoRepository productoRepository;
	
	public ProductoServiceImpl(ProductoRepository productoRepository) {
		this.productoRepository = productoRepository;
	}

	@Override
	public Optional<ProductoEntity> findById(Integer id) throws ServiceException {
		try {
			return this.productoRepository.findById(id);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@Override
	public List<ProductoEntity> findAll() throws ServiceException {
		try {
			return this.productoRepository.findByDescripcion("%");
			//return this.productoRepository.findAll();
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasAnyRole('ADMIN','SUPER')")
	@Override
	public ProductoEntity save(ProductoEntity productoEntity) throws ServiceException {
		try {
			productoEntity.setEstado("1");
			return this.productoRepository.save(productoEntity);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasAnyRole('ADMIN','SUPER')")
	@Override
	public ProductoEntity update(Integer id, ProductoEntity productoEntity) throws ServiceException {
		try {
			Optional<ProductoEntity> optProductoEntity = productoRepository.findById(id);

			if (optProductoEntity.isPresent()) {
				ProductoEntity oProductoEntity = optProductoEntity.get();
				oProductoEntity.setId(id);
				oProductoEntity.setDescripcion(productoEntity.getDescripcion());
				oProductoEntity.setPrecio(productoEntity.getPrecio());
				oProductoEntity.setExistencia(productoEntity.getExistencia());

				return this.productoRepository.save(oProductoEntity);
			}

			return this.productoRepository.save(productoEntity);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasRole('ADMIN')")
	@Transactional
	@Override
	public void delete(Integer id) throws ServiceException {
		try {
			Optional<ProductoEntity> optProductoEntity = productoRepository.findById(id);

			if (optProductoEntity.isEmpty()) {
				throw new ServiceException(String.format("No existe producto con el id %s", id));
			}
			productoRepository.updateEstado(id);
		} catch (Exception e) {
			throw new ServiceException(e);
		}	
	}
}
