package CadenaDeCaracteres;


public class _11_ExpresionesRegulares
{
    public static void main(String[] args)
    {
        // boolean matches(String regex)
        // 1º Creamos el objeto de la clase String
        String telefono = new String("600123456");
        String correo = new String("pepe@mail.com");
        // 2º Creamos una variable para especificar el 'patrón'
        String regexTelefono = "([+][3][4])?[679][0-9]{8}";
        String regexEmail = "[a-zA-ZñÑ0-9_-]+@[a-zA-Z]+[.](com|org|es)";
        // 3º Comprobamos si la cadena cumple con el patrón indicado
        // Comprobamos que el objeto teléfono realmente es un número de 9 digitos
        boolean bTelefono = telefono.matches(regexTelefono);
        boolean bEmail = correo.matches(regexEmail);
        // 4º Mostramos información
        if(bTelefono) System.out.println("El teléfono es válido");
        else System.out.println("El teléfono NO es válido");
        if(bEmail) System.out.println("El email es válido");
        else System.out.println("El email NO es válido");
    }
}
