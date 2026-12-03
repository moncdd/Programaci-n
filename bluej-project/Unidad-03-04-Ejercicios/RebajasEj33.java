
public class RebajasEj33
{
    // Atributos
    private double precioOriginal, precioRebajado;
    
    // Métodos constructores
    public RebajasEj33()
    {
        this.precioOriginal = 0.0;
        this.precioRebajado = 0.0;
    }
    
    public RebajasEj33(double p_precioOriginal, double p_precioRebajado)
    {
        this.precioOriginal = p_precioOriginal;
        this.precioRebajado = p_precioRebajado;
    }
    
    // Métodos getter
    public double getPrecioOriginal()
    {
        return this.precioOriginal;
    }
    
    public double getPrecioRebajado()
    {
        return this.precioRebajado;
    }
    
    // Métodos setter
    public void setPrecioOriginal(double p_precioOriginal)
    {
        this.precioOriginal = p_precioOriginal;
    }
    
    public void setPrecioRebajado(double p_precioRebajado)
    {
        this.precioRebajado = p_precioRebajado;
    }
    
    // Métodos específicos de la clase
    public static double descubrePorcentaje(double p_precioOriginal, double p_precioRebajado)
    {
        // double descuento = (precioOriginal - precioRebajado)/precioOriginal*100;
        // return descuento;
        return (p_precioOriginal - p_precioRebajado)/p_precioOriginal*100;
    }
    
    // toString()
    @Override
    public String toString()
    {
        return "RebajasEj33 {precioOriginal = "+this.precioOriginal+", precioRebajado = "+this.precioRebajado+"}";
    }
    
    public static void main(String[] args)
    {
        double descuento;
        // Declaramos un objeto
        RebajasEj33 producto1 = new RebajasEj33();
        
        // Damos valor a los precios...
        producto1.setPrecioOriginal(100.0);
        producto1.setPrecioRebajado(20.0);
        
        // Calculamos porcentaje
        descuento = RebajasEj33.descubrePorcentaje(producto1.getPrecioOriginal(),producto1.getPrecioRebajado());
        System.out.println(descuento);
    }
}
