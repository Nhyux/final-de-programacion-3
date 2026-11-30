package unlar.edu.ar.final_de_programacion_3.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import unlar.edu.ar.final_de_programacion_3.model.*;
import unlar.edu.ar.final_de_programacion_3.repository.MaterialRepository;
import unlar.edu.ar.final_de_programacion_3.repository.SocioRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;

    public DataInitializer(MaterialRepository materialRepository, SocioRepository socioRepository) {
        this.materialRepository = materialRepository;
        this.socioRepository = socioRepository;
    }

    @Override
    public void run(String... args) {
        materialRepository.guardar(new Libro("LIB-001", "Clean Code", true, "Robert C. Martin"));
        materialRepository.guardar(new Libro("LIB-002", "El Principito", true, "Antoine de Saint-Exupéry"));
        materialRepository.guardar(new Revista("REV-001", "National Geographic", true, 245));
        materialRepository.guardar(new Revista("REV-002", "Muy Interesante", true, 112));

        socioRepository.guardar(new SocioRegular(1, "Juan Pérez"));
        socioRepository.guardar(new SocioPremium(2, "María Gómez"));
    }
}