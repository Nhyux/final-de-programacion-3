package unlar.edu.ar.final_de_programacion_3.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import unlar.edu.ar.final_de_programacion_3.model.Socio;

@Repository
public class SocioRepository {
    private final Map<Integer, Socio> socios = new HashMap<>();

    public void guardar(Socio socio) {
        socios.put(socio.getId(), socio);
    }

    public Optional<Socio> buscarPorId(int id) {
        return Optional.ofNullable(socios.get(id));
    }
}