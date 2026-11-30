package unlar.edu.ar.final_de_programacion_3.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import lombok.Data;

@Data
public class DnisRequestDTO {
    @NotEmpty(message = "La lista de DNIs no puede estar vacía")
    private List<String> dnis;
}