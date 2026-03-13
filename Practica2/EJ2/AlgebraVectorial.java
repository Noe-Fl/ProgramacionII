package ProgramacionII.Practica2.EJ2;

public class AlgebraVectorial {

    private double ax, ay;
    private double bx, by;

    // Constructor vacío
    public AlgebraVectorial() {
        ax = 0;
        ay = 0;
        bx = 0;
        by = 0;
    }

    // Constructor con parámetros
    public AlgebraVectorial(double ax, double ay, double bx, double by) {
        this.ax = ax;
        this.ay = ay;
        this.bx = bx;
        this.by = by;
    }

    // Producto punto
    public double productoPunto() {
        return ax * bx + ay * by;
    }

    // Magnitud de un vector
    public double magnitud(double x, double y) {
        return Math.sqrt(x * x + y * y);
    }

    /*-------------------------------------------------------
      PERPENDICULARIDAD
    -------------------------------------------------------*/

    // (a) Si |a + b| = |a − b|
    public boolean perpendicularA() {

        double sumaX = ax + bx;
        double sumaY = ay + by;

        double restaX = ax - bx;
        double restaY = ay - by;

        double magSuma = magnitud(sumaX, sumaY);
        double magResta = magnitud(restaX, restaY);

        return magSuma == magResta;
    }

    // (b) Si |a − b| = |b − a|
    public boolean perpendicularB() {

        double resta1 = magnitud(ax - bx, ay - by);
        double resta2 = magnitud(bx - ax, by - ay);

        return resta1 == resta2;
    }

    // (c) Si a · b = 0
    public boolean perpendicularC() {
        return productoPunto() == 0;
    }

    // (d) Si |a + b|² = |a|² + |b|²
    public boolean perpendicularD() {

        double sumaX = ax + bx;
        double sumaY = ay + by;

        double magSuma2 = Math.pow(magnitud(sumaX, sumaY), 2);
        double magA2 = Math.pow(magnitud(ax, ay), 2);
        double magB2 = Math.pow(magnitud(bx, by), 2);

        return magSuma2 == (magA2 + magB2);
    }

    /*-------------------------------------------------------
      PARALELISMO
    -------------------------------------------------------*/

    // (e) Si a = r b
    public boolean paralelaE() {

        if (bx == 0 || by == 0) {
            return false;
        }

        double r1 = ax / bx;
        double r2 = ay / by;

        return r1 == r2;
    }

    // (f) Si a × b = 0
    public boolean paralelaF() {
        return (ax * by - ay * bx) == 0;
    }

    /*-------------------------------------------------------
      PROYECCION
    -------------------------------------------------------*/

    // (g) Proyección de a sobre b
    public void proyeccion() {

        double prod = productoPunto();
        double magB = magnitud(bx, by);

        double escalar = prod / (magB * magB);

        double px = escalar * bx;
        double py = escalar * by;

        System.out.println("Proyeccion de a sobre b: (" + px + ", " + py + ")");
    }

    /*-------------------------------------------------------
      COMPONENTE
    -------------------------------------------------------*/

    // (h) Componente de a en la dirección de b
    public double componente() {

        double prod = productoPunto();
        double magB = magnitud(bx, by);

        return prod / magB;
    }
}
