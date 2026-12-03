import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControlVencimientos {
    private final List<String> historialDevoluciones = new ArrayList<>();
    private double totalMultasAcumuladas;

    public double procesarDevolucion(Prestable material, int dias) {
        if (material == null) {
            throw new IllegalArgumentException("El material prestado no puede ser nulo.");
        }
        int diasNormalizados = Math.max(0, dias);
        double multa = material.calcularMultaDemora(diasNormalizados);
        totalMultasAcumuladas += multa;

        String registro = String.format("[%s] \"%s\" | Atraso: %d días | Multa: $%.2f",
                material.getTipoRecurso(), material.getTitulo(), diasNormalizados, multa);
        historialDevoluciones.add(registro);
        System.out.println("Devolución procesada -> " + registro);
        return multa;
    }

    public double getTotalMultasAcumuladas() {
        return totalMultasAcumuladas;
    }

    public List<String> getHistorialDevoluciones() {
        return Collections.unmodifiableList(historialDevoluciones);
    }
}