package ProgramacionII.Practica2.EJ2;

public class Main {

    public static void main(String[] args) {

        AlgebraVectorial v = new AlgebraVectorial(2, 4, 1, 2);

        System.out.println("Producto punto: " + v.productoPunto());

        // PERPENDICULARIDAD
        System.out.println("Inciso (a): " + v.perpendicularA());
        System.out.println("Inciso (b): " + v.perpendicularB());
        System.out.println("Inciso (c): " + v.perpendicularC());
        System.out.println("Inciso (d): " + v.perpendicularD());

        // PARALELISMO
        System.out.println("Inciso (e): " + v.paralelaE());
        System.out.println("Inciso (f): " + v.paralelaF());

        // PROYECCION
        v.proyeccion();

        // COMPONENTE
        System.out.println("Inciso (h) Componente: " + v.componente());
    }
}
