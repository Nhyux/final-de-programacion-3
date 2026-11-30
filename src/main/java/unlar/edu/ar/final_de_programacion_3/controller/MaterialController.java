package unlar.edu.ar.final_de_programacion_3.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unlar.edu.ar.final_de_programacion_3.dto.MaterialResponseDTO;
import unlar.edu.ar.final_de_programacion_3.service.PrestamoService;

@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private final PrestamoService prestamoService;

    public MaterialController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<MaterialResponseDTO>> obtenerDisponibles() {
        return ResponseEntity.ok(prestamoService.listarDisponibles());
    }
}
