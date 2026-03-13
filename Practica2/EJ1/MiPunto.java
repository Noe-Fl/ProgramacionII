public class MiPunto {

    private double x;
    private double y;

    public MiPunto() {
        this.x = 0;
        this.y = 0;
    }

    public MiPunto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distancia(MiPunto punto) {
        double dx = punto.x - this.x;
        double dy = punto.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double distancia(double x, double y) {
        double dx = x - this.x;
        double dy = y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}