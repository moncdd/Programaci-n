package CadenaDeCaracteres;


public class _03_CadenaCaracteresContains
{
    public static void main(String[] args)
    {
        // declaramos una variable del tipo cadena de caracteres
        String cadena1;
        String cadena2 = "Mi variable";
        
        // declaramos dos objetos de la clase String
        String objCad1 = new String(); // por defecto
        String objCad2 = new String("Mi objeto"); // parametrizado
        
        // boolean	contains(CharSequence s)
        boolean b = objCad2.contains("obj");
        if(b) System.out.println("El fragmento está contenido");
        else System.out.println("El fragmento NO está contenido");
    }
}
