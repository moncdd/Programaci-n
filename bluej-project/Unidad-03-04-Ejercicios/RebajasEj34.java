
public class RebajasEj34
{
    // Métodos específicos de la clase
    public static double descubrePorcentaje(double p_precioOriginal, double p_precioRebajado)
    {
        // double descuento = (precioOriginal - precioRebajado)/precioOriginal*100;
        // return descuento;
        return (p_precioOriginal - p_precioRebajado)/p_precioOriginal*100;
    }
    
    public static void main(String[] args)
    {
             
        // Calculamos porcentaje
        double descuento = RebajasEj34.descubrePorcentaje(100.0,20.0);
        System.out.println(descuento);
    }
}
