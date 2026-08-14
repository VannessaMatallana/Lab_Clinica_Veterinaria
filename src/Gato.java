public class Gato extends Animal implements Vacunable, Asegurable {
    private boolean esEsterilizado;
    private int contadorVacunas = 0;

    public Gato(String nombre, int edad, String nombreDueno, boolean esEsterilizado) {
        super(nombre, edad, nombreDueno);
        this.esEsterilizado = esEsterilizado;
    }

    @Override
    public double calcularCostoConsulta() {
        return 38000.0;
    }

    @Override
    public void registrarVacuna(String nombre) {
        contadorVacunas++;
        System.out.println("Vacuna " + nombre + " registrada para el gato " + this.nombre);
    }

    @Override
    public int getVacunasAplicadas() {
        return contadorVacunas;
    }

    @Override
    public double calcularPrimaSeguro() {
        return esEsterilizado ? 120000.0 : 200000.0;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-GATO-" + nombre.toUpperCase();
    }
}
