
public class RebajasEj32
{
    // Atributos
    private double precioOriginal, precioRebajado, descuento;
    
    // Métodos constructores
    public RebajasEj32()
    {
        this.precioOriginal = 0.0;
        this.precioRebajado = 0.0;
        this.descuento = 0.0;
    }
    
    public RebajasEj32(double p_precioOriginal, double p_precioRebajado)
    {
        this.precioOriginal = p_precioOriginal;
        this.precioRebajado = p_precioRebajado;
        this.descuento = this.descubrePorcentaje(p_precioOriginal, p_precioRebajado);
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
    
    public double getDescuento()
    {
        return this.descuento;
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
    
    public void setDescuento(double p_descuento)
    {
        this.descuento = p_descuento;
    }
    
    // Métodos específicos de la clase
    public double descubrePorcentaje(double p_precioOriginal, double p_precioRebajado)
    {
        // double descuento = (precioOriginal - precioRebajado)/precioOriginal*100;
        // return descuento;
        return (p_precioOriginal - p_precioRebajado)/p_precioOriginal*100;
    }
    
    // toString()
    @Override
    public String toString()
    {
        return "RebajasEj32 {precioOriginal = "+this.precioOriginal+", precioRebajado = "+this.precioRebajado+", descuento = "+this.descuento+"}";
    }
    
    public static void main(String[] args)
    {
        // Declaramos un objeto
        RebajasEj32 producto1 = new RebajasEj32();
        
        // Damos valor a los precios...
        producto1.setPrecioOriginal(100.0);
        producto1.setPrecioRebajado(20.0);
        
        System.out.println(producto1);
    }
}
