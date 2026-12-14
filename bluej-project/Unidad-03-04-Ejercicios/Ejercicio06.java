/** Realiza una clase Numero que almacene un número entero y tenga las siguientes características: 
 *  Constructor por defecto que inicializa a 0 el número interno. 
 *  Constructor que inicializa el número interno 
 *  Método añade que permite sumarle un número al valor interno. El número a sumar se pasa por parámetro. 
 *  Método resta que resta un número al valor interno. 
 *  Método getValor. Devuelve el valor interno. 
 *  Método getDoble. Devuelve el doble del valor interno. 
 *  Método getTriple. Devuelve el triple del valor interno 
 *  Método setNumero. Inicializa de nuevo el valor interno 
 *  Haz una clase de prueba para probar la clase. 
 *  Extra: crea un método que asigne un valor aleatorio al número. 
 *  Para ello, busca información de cómo crear un número aleatorio.  
 */
public class Ejercicio06 {
    public static void main(String[] args) 
    {
        // instancio un objeto de la clase Numero
        Numero num1 = new Numero();

        // extra: asigna un valor aleatorio
        num1.aleatorio(1, 1000);

        System.out.println(num1);
        // pruebo que todo funciona
        System.out.println("Tu número elegido es "+num1.getValor());
        System.out.println("El doble es "+num1.getDoble());
        num1.setNumero(5);
        num1.aniade(3);
        System.out.println("Tu número elegido es "+num1.getValor());
        System.out.println("El triple es "+num1.getTriple());
    }
}
