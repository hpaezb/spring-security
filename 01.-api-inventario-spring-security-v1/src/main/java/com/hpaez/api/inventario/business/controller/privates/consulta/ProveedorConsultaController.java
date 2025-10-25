package com.hpaez.api.inventario.business.controller.privates.consulta;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hpaez.api.inventario.business.entity.ProveedorEntity;
import com.hpaez.api.inventario.business.services.ProveedorService;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_INTERNAL_ERROR;

@RestController
@RequestMapping("/private/api/v1/proveedores/consulta")
public class ProveedorConsultaController {
	private Map<String, String> map = new HashMap<>();	
	private final ProveedorService proveedorService;

	public ProveedorConsultaController(ProveedorService proveedorService) {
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
}
