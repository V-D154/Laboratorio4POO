public class Gato extends Mascota {
    private boolean esDeInterior ;
    public Gato(String nombre, int edad, boolean esDeInterior){
        super(nombre, edad);
        this.esDeInterior = esDeInterior;
    }
    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("maullar ");
    }
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("chao");
    }

    @Override
    public String toString() {
        return "nombre  " + nombre + " edad " + edad + " es de interior  " + esDeInterior;
    }
}