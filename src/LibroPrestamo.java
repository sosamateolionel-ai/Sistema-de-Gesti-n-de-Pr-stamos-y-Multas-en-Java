public class LibroPrestamo implements Prestable {
    private final String titulo;
    private final double multaDiaria;

    public LibroPrestamo(String titulo, double multaDiaria) {
        this.titulo = titulo;
        this.multaDiaria = Math.max(0.0, multaDiaria);
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String getTipoRecurso() {
        return "Libro Físico";
    }

    @Override
    public double calcularMultaDemora(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        // 1 día de gracia antes de cobrar recargo diario
        int diasFacturables = Math.max(0, diasAtraso - 1);
        return diasFacturables * multaDiaria;
    }
}