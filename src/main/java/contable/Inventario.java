package contable;

public class Inventario {
    public static double calcular(double stock, double vendidos) {
        return stock - vendidos;
    }
}
