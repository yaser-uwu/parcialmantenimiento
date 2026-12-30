package contable;

public class Descuentos {
    public static double calcular(double precio, double porcentaje) {
        return precio - precio * porcentaje / 100.0D;
    }
}
