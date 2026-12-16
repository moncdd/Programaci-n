package CadenaDeCaracteres;


public class _04_CadenaCaracteresEndsWith
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // boolean	endsWith(String suffix)
        boolean b = objCad2.endsWith("obj");
        if(b) System.out.println("El fragmento está al final");
        else System.out.println("El fragmento NO está al final");
    }
}
