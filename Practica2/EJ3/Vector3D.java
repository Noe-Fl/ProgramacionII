package ProgramacionII.Practica2.EJ3;

public class Vector3D {

    private double a1, a2, a3;

    // Constructor vacío
    public Vector3D() {
        a1 = 0;
        a2 = 0;
        a3 = 0;
    }

    // Constructor con parámetros
    public Vector3D(double a1, double a2, double a3) {
        this.a1 = a1;
        this.a2 = a2;
        this.a3 = a3;
    }

    /*-----------------------------------------
      (a) SUMA DE DOS VECTORES
      c = a + b
    -----------------------------------------*/
    public Vector3D suma(Vector3D b) {

        double x = this.a1 + b.a1;
        double y = this.a2 + b.a2;
        double z = this.a3 + b.a3;

        return new Vector3D(x, y, z);
    }

    /*-----------------------------------------
      (b) MULTIPLICACION POR ESCALAR
      b = r * a
    -----------------------------------------*/
    public Vector3D multiplicarEscalar(double r) {

        double x = r * a1;
        double y = r * a2;
        double z = r * a3;

        return new Vector3D(x, y, z);
    }

    /*-----------------------------------------
      (c) LONGITUD DEL VECTOR
      |a| = sqrt(a1² + a2² + a3²)
    -----------------------------------------*/
    public double longitud() {
        return Math.sqrt(a1 * a1 + a2 * a2 + a3 * a3);
    }

    /*-----------------------------------------
      (d) VECTOR NORMAL
      b = a / |a|
    -----------------------------------------*/
    public Vector3D normal() {

        double mag = longitud();

        double x = a1 / mag;
        double y = a2 / mag;
        double z = a3 / mag;

        return new Vector3D(x, y, z);
    }

    /*-----------------------------------------
      (e) PRODUCTO ESCALAR
      a · b
    -----------------------------------------*/
    public double productoEscalar(Vector3D b) {

        return (a1 * b.a1) + (a2 * b.a2) + (a3 * b.a3);
    }

    /*-----------------------------------------
      (f) PRODUCTO VECTORIAL
      a × b
    -----------------------------------------*/
    public Vector3D productoVectorial(Vector3D b) {

        double x = (a2 * b.a3) - (a3 * b.a2);
        double y = (a3 * b.a1) - (a1 * b.a3);
        double z = (a1 * b.a2) - (a2 * b.a1);

        return new Vector3D(x, y, z);
    }

    // Metodo para mostrar el vector
    public void mostrar() {
        System.out.println("(" + a1 + ", " + a2 + ", " + a3 + ")");
    }
}
