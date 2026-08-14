public class Perro extends Animal implements Vacunable, Asegurable {
    private String raza;
    private int contadorVacunas = 0;

    public Perro(String nombre, int edad, String nombreDueno, String raza) {
        super(nombre, edad, nombreDueno);
        this.raza = raza;
    }

    @Override
    public double calcularCostoConsulta() {
        return 45000.0 + (3000.0 * edad);
    }

    @Override
    public void registrarVacuna(String nombre) {
        contadorVacunas++;
        System.out.println("Vacuna " + nombre + " registrada para el perro " + this.nombre);
    }

    @Override
    public int getVacunasAplicadas() {
        return contadorVacunas;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 80000.0 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-PERRO-" + nombre.toUpperCase();
    }
}

