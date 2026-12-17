package CadenaDeCaracteres;


public class _11_ExpresionesRegulares
{
    public static void main(String[] args)
    {
        // boolean matches(String regex)
        // 1º Creamos el objeto de la clase String
        String telefono = new String("600123456");
        // 2º Creamos una variable para especificar el 'patrón'
        String regex = "";
        // 3º Comprobamos si la cadena cumple con el patrón indicado
        // Comprobamos que el objeto teléfono realmente es un número de 9 digitos
        boolean bTelefono = telefono.matches(regex);
        // 4º Mostramos información
        if(bTelefono) System.out.println("El teléfono es válido");
        else System.out.println("El teléfono NO es válido");
    }
}
