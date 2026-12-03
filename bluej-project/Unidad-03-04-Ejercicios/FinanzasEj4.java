
public class FinanzasEj4
{
    // Constantes que se encargan del cambio de divisas
    private static final double DOLAR_EURO = 0.92;
    private static final double EURO_DOLAR = 1.08;
    
    
    public static double dolaresToEuros(double dolares)
    {
        return dolares * DOLAR_EURO;
    }
    
    public static double eurosToDolares(double euros)
    {   
        return euros * EURO_DOLAR;
    }
    
    public static void main(String[] args)
    {
        System.out.println("100 dólares son "+FinanzasEj4.dolaresToEuros(100.0)+" euros");
        System.out.println("100 euros son "+FinanzasEj4.eurosToDolares(100.0)+" dólares");
    }
}
