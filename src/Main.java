public class Main {
    public static void main(String[] args) {
        ControlVencimientos control = new ControlVencimientos();

        Prestable recurso = new LibroPrestamo("Arquitectura de Sistemas Distribuidos", 500.0);
        control.procesarDevolucion(recurso, 4);

        recurso = new RevistaPrestamo("IEEE Software - Vol. 42", 250.0, 2000.0);
        control.procesarDevolucion(recurso, 10);

        recurso = new TesisPrestamo("Modelado de Redes Neuronales en Edge Computing", 800.0);
        control.procesarDevolucion(recurso, 7);

        recurso = new LibroPrestamo("Patrones de Diseño en Java", 500.0);
        control.procesarDevolucion(recurso, 0);

        System.out.printf("%nTotal de multas recaudadas en la sesión: $%.2f%n",
                control.getTotalMultasAcumuladas());
    }
}