package CadenaDeCaracteres;


public class _07_CadenaCaracteresLength
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // int	length()
        int tamanio = objCad2.length();
        System.out.println("El tamaño de la cadena es: "+tamanio);
        
        System.out.println("El tamaño del array del main es: "+args.length);
    }
}
