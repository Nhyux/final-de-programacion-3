package unlar.edu.ar.final_de_programacion_3.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import unlar.edu.ar.final_de_programacion_3.dto.*;
import unlar.edu.ar.final_de_programacion_3.exception.BusinessRuleException;
import unlar.edu.ar.final_de_programacion_3.exception.ResourceNotFoundException;
import unlar.edu.ar.final_de_programacion_3.model.*;
import unlar.edu.ar.final_de_programacion_3.repository.MaterialRepository;
import unlar.edu.ar.final_de_programacion_3.repository.SocioRepository;
import unlar.edu.ar.final_de_programacion_3.service.strategy.*;

@Service
public class PrestamoService {

    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;

    public PrestamoService(MaterialRepository materialRepository, SocioRepository socioRepository) {
        this.materialRepository = materialRepository;
        this.socioRepository = socioRepository;
    }

    public PrestamoResponseDTO prestar(PrestarRequestDTO request) {
        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial())
                .orElseThrow(() -> new ResourceNotFoundException("No existe material con código: " + request.getCodigoMaterial()));

        Socio socio = socioRepository.buscarPorId(request.getSocioId())
                .orElseThrow(() -> new ResourceNotFoundException("No existe socio con ID: " + request.getSocioId()));

        if (!material.isDisponible()) {
            throw new BusinessRuleException("El material '" + material.getTitulo() + "' ya se encuentra prestado.");
        }

        material.setDisponible(false);
        materialRepository.guardar(material);

        return new PrestamoResponseDTO(
                "Préstamo registrado con éxito",
                material.getCodigo(),
                material.getTitulo(),
                socio.getId(),
                socio.getNombre()
        );
    }

    public DevolucionResponseDTO devolver(DevolucionRequestDTO request) {
        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial())
                .orElseThrow(() -> new ResourceNotFoundException("No existe material con código: " + request.getCodigoMaterial()));

        Socio socio = socioRepository.buscarPorId(request.getSocioId())
                .orElseThrow(() -> new ResourceNotFoundException("No existe socio con ID: " + request.getSocioId()));

        if (material.isDisponible()) {
            throw new BusinessRuleException("El material '" + material.getTitulo() + "' no figura como prestado.");
        }

        MultaStrategy strategy = resolverEstrategia(request.getTipoEstrategia());
        double multaBase = strategy.calcular(request.getDiasAtraso());
        double multaFinal = socio.aplicarBeneficio(multaBase);

        material.setDisponible(true);
        materialRepository.guardar(material);

        String tipoSocio = (socio instanceof SocioPremium) ? "PREMIUM (50% desc.)" : "REGULAR";
        String nombreEstrategia = (request.getTipoEstrategia() == null || request.getTipoEstrategia().isBlank())
                ? "NORMAL" : request.getTipoEstrategia().toUpperCase();

        return new DevolucionResponseDTO(
                "Devolución registrada con éxito",
                material.getCodigo(),
                material.getTitulo(),
                socio.getNombre(),
                tipoSocio,
                request.getDiasAtraso(),
                nombreEstrategia,
                multaBase,
                multaFinal
        );
    }

    public List<MaterialResponseDTO> listarDisponibles() {
        return materialRepository.listarTodos().stream()
                .filter(Material::isDisponible)
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public DnisResponseDTO depurarDnisDuplicados(DnisRequestDTO request) {
        Set<String> unicos = new HashSet<>(request.getDnis());
        return new DnisResponseDTO(
                request.getDnis().size(),
                unicos.size(),
                unicos
        );
    }

    private MultaStrategy resolverEstrategia(String tipo) {
        if (tipo == null || tipo.isBlank() || tipo.equalsIgnoreCase("NORMAL")) {
            return new MultaNormal();
        }
        return switch (tipo.toUpperCase()) {
            case "CAMPANIA" -> new MultaCampania();
            case "FIN_DE_SEMANA" -> new MultaFinDeSemana();
            default -> throw new BusinessRuleException("Estrategia de multa inválida: " + tipo + ". Use NORMAL, CAMPANIA o FIN_DE_SEMANA.");
        };
    }

    private MaterialResponseDTO convertirADTO(Material m) {
        if (m instanceof Libro libro) {
            return new MaterialResponseDTO(libro.getCodigo(), libro.getTitulo(), "LIBRO", "Autor: " + libro.getAutor(), libro.isDisponible());
        } else if (m instanceof Revista revista) {
            return new MaterialResponseDTO(revista.getCodigo(), revista.getTitulo(), "REVISTA", "Edición N° " + revista.getNumeroEdicion(), revista.isDisponible());
        }
        return new MaterialResponseDTO(m.getCodigo(), m.getTitulo(), "MATERIAL", "-", m.isDisponible());
    }
}