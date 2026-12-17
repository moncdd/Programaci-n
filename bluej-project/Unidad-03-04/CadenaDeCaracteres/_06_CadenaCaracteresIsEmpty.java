package CadenaDeCaracteres;


public class _06_CadenaCaracteresIsEmpty
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // boolean	isEmpty()
        boolean b = objCad2.isEmpty();
        if(b) System.out.println("La cadena está vacía");
        else System.out.println("La cadena NO está vacía");
    }
}
