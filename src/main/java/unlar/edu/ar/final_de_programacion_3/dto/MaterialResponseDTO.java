package unlar.edu.ar.final_de_programacion_3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MaterialResponseDTO {
    private String codigo;
    private String titulo;
    private String tipo;
    private String detalle; // Autor o Número de Edición
    private boolean disponible;
}