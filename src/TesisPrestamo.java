public class TesisPrestamo implements Prestable {
    private final String titulo;
    private final double multaDiariaBase;
    private static final int UMBRAL_RECARGO_EXTRA = 5;
    private static final double MULTIPLICADOR_EXTRA = 1.5;

    public TesisPrestamo(String titulo, double multaDiariaBase) {
        this.titulo = titulo;
        this.multaDiariaBase = Math.max(0.0, multaDiariaBase);
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String getTipoRecurso() {
        return "Tesis Doctoral";
    }

    @Override
    public double calcularMultaDemora(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        int diasNormales = Math.min(diasAtraso, UMBRAL_RECARGO_EXTRA);
        int diasExcedentes = Math.max(0, diasAtraso - UMBRAL_RECARGO_EXTRA);
        return (diasNormales * multaDiariaBase) + (diasExcedentes * multaDiariaBase * MULTIPLICADOR_EXTRA);
    }
}