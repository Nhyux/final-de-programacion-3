package unlar.edu.ar.final_de_programacion_3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DevolucionResponseDTO {
    private String mensaje;
    private String codigoMaterial;
    private String tituloMaterial;
    private String socio;
    private String tipoSocio;
    private int diasAtraso;
    private String estrategiaAplicada;
    private double multaBase;
    private double multaFinalConBeneficio;
}