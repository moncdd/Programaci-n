package CadenaDeCaracteres;


public class _02_CadenaCaracteresConcat
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // String	concat(String str)
        String st = objCad2.concat(" es muy chulo!");
        System.out.println(st);
    }
}
