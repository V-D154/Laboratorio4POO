public class Perro extends Mascota {
    private String raza;

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad);
        this.raza = raza;

    }

    public void hacerSonido() {
        super.hacerSonido();
        System.out.println("ladrido");
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("hola");
    }
    @Override
    public String toString() {
        return "nombre  " + nombre + " edad  " + edad + " raza  " + raza;
    }
}