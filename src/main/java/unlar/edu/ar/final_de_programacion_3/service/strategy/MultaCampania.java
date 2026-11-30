package unlar.edu.ar.final_de_programacion_3.service.strategy;

public class MultaCampania implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        if (diasAtraso <= 0) return 0;
        return diasAtraso * 60.0;
    }
}