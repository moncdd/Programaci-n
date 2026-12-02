
public class _08_Tienda
{
    // Creamos el main en esta clase
    public static void main(String[] args)
    {
        // Instanciamos el objeto de esta clase
        _08_Smartphone miTelefono = new _08_Smartphone();
        _08_Smartphone miIphoncito = new _08_Smartphone("Iphone","15",849.99);
               
        // Mostramos por pantalla...
        System.out.println("Marca: "+miTelefono.getMarca());
        System.out.println("Modelo: "+miTelefono.getModelo());
        System.out.println("Precio: "+miTelefono.getPrecio());
        System.out.println("Marca I: "+miIphoncito.getMarca());
        System.out.println("Modelo I: "+miIphoncito.getModelo());
        System.out.println("Precio I: "+miIphoncito.getPrecio());
        
        // Llamamos mediante el método llamada
        System.out.println(miTelefono.llamada("9100000"));
        
        // Llamamos al método bizum
        miTelefono.bizum("6086589", 25.8);
        
        // Bajamos el precio de Iphone
        miIphoncito.setPrecio(29.99);
        System.out.println("Precio actualziado I: "+miIphoncito.getPrecio());
        
        // Imprimimos el objeto
        System.out.println(miIphoncito);
    }
}
