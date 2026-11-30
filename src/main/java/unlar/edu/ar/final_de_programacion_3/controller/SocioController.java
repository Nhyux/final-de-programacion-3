package unlar.edu.ar.final_de_programacion_3.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unlar.edu.ar.final_de_programacion_3.dto.DnisRequestDTO;
import unlar.edu.ar.final_de_programacion_3.dto.DnisResponseDTO;
import unlar.edu.ar.final_de_programacion_3.service.PrestamoService;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private final PrestamoService prestamoService;

    public SocioController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/depurar-duplicados")
    public ResponseEntity<DnisResponseDTO> depurarDuplicados(@Valid @RequestBody DnisRequestDTO request) {
        return ResponseEntity.ok(prestamoService.depurarDnisDuplicados(request));
    }
}