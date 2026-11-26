
public class _08_Smartphone
{
    // Atributos
    public String marca;
    public String modelo;
    public double precio;
    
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
     
    // Métodos
    public String llamada(String numTelefono)
    {
        return ("¿Hola? ¿Quién eres?");
    }
    
    public void bizum(String numTelefono,double cantidad)
    {
        System.out.println("Dinero enviado.");
    }
    
    // Creamos el main en esta clase
    public static void main(String[] args)
    {
        // Instanciamos el objeto de esta clase
        _08_Smartphone miTelefono = new _08_Smartphone();
        _08_Smartphone miIphoncito = new _08_Smartphone("Iphone","15",849.99);
               
        // Mostramos por pantalla...
        System.out.println("Marca: "+miTelefono.marca);
        System.out.println("Modelo: "+miTelefono.modelo);
        System.out.println("Precio: "+miTelefono.precio);
        System.out.println("Marca I: "+miIphoncito.marca);
        System.out.println("Modelo I: "+miIphoncito.modelo);
        System.out.println("Precio I: "+miIphoncito.precio);
        
        // Llamamos mediante el método llamada
        System.out.println(miTelefono.llamada("9100000"));
        
        // Llamamos al método bizum
        miTelefono.bizum("6086589", 25.8);
    }
}
