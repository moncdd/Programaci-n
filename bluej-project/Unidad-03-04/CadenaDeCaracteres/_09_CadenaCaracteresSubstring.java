package CadenaDeCaracteres;


public class _09_CadenaCaracteresSubstring
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // String	substring(int beginIndex)
        // String	substring(int beginIndex, int endIndex)
        String st = objCad2.substring(3);
        System.out.println(st);
    }
}
