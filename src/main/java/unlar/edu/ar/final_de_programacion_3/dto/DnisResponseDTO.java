package unlar.edu.ar.final_de_programacion_3.dto;

import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DnisResponseDTO {
    private int cantidadOriginal;
    private int cantidadUnicos;
    private Set<String> dnisUnicos;
}