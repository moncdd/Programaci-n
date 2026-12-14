/** Realiza una clase MiNumero que proporcione 
 * el doble, el triple y cuádruple de un número 
 * proporcionado en su constructor 
 * (realiza un método para doble, otro para triple y otro para cuádruple). 
 * Haz una clase de prueba para probar que los métodos funcionan correctamente.  
 */
public class Ejercicio05 {
    public static void main(String[] args) 
    {
        // instancio el objeto de la clase MiNumero
        MiNumero num = new MiNumero(5);
        // pruebo que todo funciona
        System.out.println("Tu número elegido es "+num.getMiNumero());
        System.out.println("El doble es "+num.doble());
        System.out.println("El triple es "+num.triple());
        System.out.println("El cuadruple es "+num.cuadruple());
        // cambio mi número
        num.setMiNumero(8);
        // pruebo que todo funciona
        System.out.println(num.doble());
        System.out.println(num.triple());
        System.out.println(num.cuadruple());
    }
}
