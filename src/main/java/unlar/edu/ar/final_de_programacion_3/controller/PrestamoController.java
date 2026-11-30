package unlar.edu.ar.final_de_programacion_3.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unlar.edu.ar.final_de_programacion_3.dto.*;
import unlar.edu.ar.final_de_programacion_3.service.PrestamoService;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/prestar")
    public ResponseEntity<PrestamoResponseDTO> prestar(@Valid @RequestBody PrestarRequestDTO request) {
        return ResponseEntity.ok(prestamoService.prestar(request));
    }

    @PostMapping("/devolver")
    public ResponseEntity<DevolucionResponseDTO> devolver(@Valid @RequestBody DevolucionRequestDTO request) {
        return ResponseEntity.ok(prestamoService.devolver(request));
    }
}