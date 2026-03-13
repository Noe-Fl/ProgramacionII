package ProgramacionII.Practica2.EJ3;

public class Main {

    public static void main(String[] args) {

        Vector3D a = new Vector3D(2, 3, 4);
        Vector3D b = new Vector3D(1, 5, 2);

        // (a) Suma
        Vector3D suma = a.suma(b);
        System.out.print("Suma de vectores: ");
        suma.mostrar();

        // (b) Multiplicacion por escalar
        Vector3D escalar = a.multiplicarEscalar(3);
        System.out.print("Multiplicacion por escalar: ");
        escalar.mostrar();

        // (c) Longitud
        System.out.println("Longitud de a: " + a.longitud());

        // (d) Vector normal
        Vector3D normal = a.normal();
        System.out.print("Vector normal de a: ");
        normal.mostrar();

        // (e) Producto escalar
        System.out.println("Producto escalar: " + a.productoEscalar(b));

        // (f) Producto vectorial
        Vector3D cruz = a.productoVectorial(b);
        System.out.print("Producto vectorial: ");
        cruz.mostrar();
    }
}