public class Clinica implements Asegurable {
    private String nombreClinica;
    private String direccion;

    public Clinica(String nombreClinica, String direccion) {
        this.nombreClinica = nombreClinica;
        this.direccion = direccion;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 5000000.0;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-CLINICA-" + nombreClinica.toUpperCase();
    }
}