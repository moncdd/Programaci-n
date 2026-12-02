
public class _08_Smartphone
{
    // Atributos
    private String marca;
    private String modelo;
    private double precio;
    
    // Métodos constructores
    // se declaran con la visibilidad Y
    // el nombre de la clase
    
    // Declaro el método constructor por defecto
    public _08_Smartphone()
    {
        System.out.println("El smartphone se ha creado.");
        // Asignamos valores a los atributos
        this.marca = "Motorola";
        this.modelo = "Edge Fusion";
        this.precio = 349.99;
    }
    
    // Declaro el constructor parametrizado
    public _08_Smartphone(String p_marca,String p_modelo,double p_precio)
    {
        System.out.println("El smartphone se ha creado.");
        // Asignamos valores a los atributos
        this.marca = p_marca;
        this.modelo = p_modelo;
        this.precio = p_precio;
    }
     
    // Métodos getter/setter
    // Métodos getter
    public String getMarca()
    {
        return this.marca;
    }
    
    public String getModelo()
    {
        return this.modelo;
    }
    
    public double getPrecio()
    {
        return this.precio;
    }
    
    // Métodos setter
    public void setMarca(String p_marca)
    {
        this.marca = p_marca;
    }
    
    public void setModelo(String p_modelo)
    {
        this.modelo = p_modelo;
    }
    
    public void setPrecio(double p_precio)
    {
        this.precio = p_precio;
    }
    
    // Métodos
    public String llamada(String numTelefono)
    {
        return ("¿Hola? ¿Quién eres?");
    }
    
    public void bizum(String numTelefono,double cantidad)
    {
        System.out.println("Dinero enviado.");
    }
    
    @Override
    public String toString()
    {
        return "_08_Smartphone {marca = '"+this.marca+"',modelo = '"+this.modelo+"', precio = "+this.precio+"}";
    }
}
