//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Perro miPerro = new Perro("Rocky", 2, "Vanessa", "Criollo");
        Gato miGato = new Gato("Polar", 6, "Deisy", true);
        Ave miAve = new Ave("Lola", 1, "Luisa", 50.0);

        System.out.println("=== 1. Fichas con referencia polimórfica ===");
        Animal[] animales = {miPerro, miGato, miAve};
        for (Animal a : animales) {
            a.imprimirFicha();
            System.out.println();
        }

        System.out.println("=== 2. Vacunar los que aplican ===");
        miPerro.registrarVacuna("Rabia");
        miPerro.registrarVacuna("Parvovirus");
        miGato.registrarVacuna("Triple Felina");

        System.out.println("Vacunas de " + miPerro.getNombre() + ": " + miPerro.getVacunasAplicadas());
        System.out.println("Vacunas de " + miGato.getNombre() + ": " + miGato.getVacunasAplicadas());
        System.out.println();

        System.out.println("=== 3. Calcular las pólizas ===");
        Clinica vetCare = new Clinica("VetCare", "Calle Principal");
        Asegurable[] asegurables = {miPerro, miGato, vetCare};

        for (Asegurable aseg : asegurables) {
            System.out.println("Póliza: " + aseg.obtenerNumeroPoliza() + " | Prima anual: $" + aseg.calcularPrimaSeguro());
        }
        System.out.println();

        System.out.println("=== 4. Verificación final (Extensibilidad con Conejo) ===");
        Conejo miConejo = new Conejo("Copito", 2, "Sebastian");

        Animal[] animalesExtendido = {miPerro, miGato, miAve, miConejo};
        miConejo.imprimirFicha();
    }
}

class Conejo extends Animal {
    public Conejo(String nombre, int edad, String nombreDueno) {
        super(nombre, edad, nombreDueno);
    }

    @Override
    public double calcularCostoConsulta() {
        return 35000.0;
    }
}