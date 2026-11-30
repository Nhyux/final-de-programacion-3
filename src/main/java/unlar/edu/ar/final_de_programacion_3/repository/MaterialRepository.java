package unlar.edu.ar.final_de_programacion_3.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import unlar.edu.ar.final_de_programacion_3.model.Material;

@Repository
public class MaterialRepository {
    private final Map<String, Material> materiales = new HashMap<>();

    public void guardar(Material material) {
        materiales.put(material.getCodigo(), material);
    }

    public Optional<Material> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(materiales.get(codigo));
    }

    public List<Material> listarTodos() {
        return new ArrayList<>(materiales.values());
    }
}