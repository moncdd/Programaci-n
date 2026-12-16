package CadenaDeCaracteres;


public class _01_CadenaCaracteresCompareTo
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // int	compareTo(String anotherString)
        int iCompara = objCad1.compareTo("");
        System.out.println("El resultado de comparar las dos cadenas: "+iCompara);
    }
}
