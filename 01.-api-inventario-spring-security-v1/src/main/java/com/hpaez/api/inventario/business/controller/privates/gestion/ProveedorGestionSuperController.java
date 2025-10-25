package com.hpaez.api.inventario.business.controller.privates.gestion;

import static java.util.Objects.isNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hpaez.api.inventario.business.entity.ProveedorEntity;
import com.hpaez.api.inventario.business.services.ProveedorService;
import com.hpaez.api.inventario.business.services.ServiceException;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_INTERNAL_ERROR;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_BAD_REQUEST;

@RestController
@RequestMapping("/private/api/v1/proveedores/gestion/super")
public class ProveedorGestionSuperController {
	private Map<String, String> map = new HashMap<>();	
	private final ProveedorService proveedorService;

	public ProveedorGestionSuperController(ProveedorService proveedorService) {
		super();
		this.proveedorService = proveedorService;
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAll() {

		try {
			List<ProveedorEntity> lstProveedorEntity = this.proveedorService.findAll();
			if (lstProveedorEntity.isEmpty()) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.ok(lstProveedorEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") int id) {
		try {
			Optional<ProveedorEntity> optProveedorEntity = this.proveedorService.findById(id);
			if (optProveedorEntity.isEmpty()) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.ok(optProveedorEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@PostMapping
	public ResponseEntity<?> save(@RequestBody ProveedorEntity proveedorEntity){

		try {
			ProveedorEntity oProveedorEntity = this.proveedorService.save(proveedorEntity);
			if (isNull(oProveedorEntity)) {
				map.put("alerta", MSG_BAD_REQUEST);
				return ResponseEntity.badRequest().body(map);
			} else {
				return new ResponseEntity<>(oProveedorEntity,HttpStatus.CREATED);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable("id") int id, @RequestBody ProveedorEntity proveedorEntity){
		try {
			ProveedorEntity oProveedorEntity = this.proveedorService.update(id,proveedorEntity);
			if (isNull(oProveedorEntity)) {
				map.put("alerta", MSG_BAD_REQUEST);
				return ResponseEntity.badRequest().body(map);
			} else {
				return ResponseEntity.ok(oProveedorEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") int id){

		try {
			this.proveedorService.delete(id);
			return ResponseEntity.ok().build();
		} catch (ServiceException e) {
			map.put("error", e.getMessage());
			return ResponseEntity.badRequest().body(map);
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
}
