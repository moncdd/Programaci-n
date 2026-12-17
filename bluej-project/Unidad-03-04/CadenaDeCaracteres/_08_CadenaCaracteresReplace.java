package CadenaDeCaracteres;


public class _08_CadenaCaracteresReplace
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // String	replace(char oldChar, char newChar)
        String st = objCad2.replace("Mi","Tu");
        System.out.println(st);
    }
}
