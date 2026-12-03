public class RevistaPrestamo implements Prestable {
    private final String titulo;
    private final double multaDiaria;
    private final double topeMaximo;

    public RevistaPrestamo(String titulo, double multaDiaria, double topeMaximo) {
        this.titulo = titulo;
        this.multaDiaria = Math.max(0.0, multaDiaria);
        this.topeMaximo = Math.max(0.0, topeMaximo);
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String getTipoRecurso() {
        return "Revista Especializada";
    }

    @Override
    public double calcularMultaDemora(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        double multa = diasAtraso * multaDiaria;
        return Math.min(multa, topeMaximo);
    }
}