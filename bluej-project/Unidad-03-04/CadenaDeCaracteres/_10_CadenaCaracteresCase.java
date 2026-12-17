package CadenaDeCaracteres;


public class _10_CadenaCaracteresCase
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // String	toLowerCase()
        // String	toUpperCase()
        String stLower = objCad2.toLowerCase();
        String stUpper = objCad2.toUpperCase();
        // imprimimos....
        System.out.println(stLower);
        System.out.println(stUpper);
    }
}
