
public class CocheEj1 {
    //Atributos
    public String marca,modelo;
    
    //Métodos constructores
    public CocheEj1() 
    {
        this.marca = "Desconocida";
        this.modelo = "Desconocido";
    }

    public CocheEj1(String p_marca, String p_modelo) 
    {
        this.marca = p_marca;
        this.modelo = p_modelo;
    }

    public static void main(String[] args) {
        //Creo dos objetos
        CocheEj1 coche1 = new CocheEj1();
        CocheEj1 coche2 = new CocheEj1("Lamborghini ","Aventador");
        
        // Imprimo....
        System.out.println("Coche {marca = "+coche1.marca+",modelo = "+coche1.modelo+"}");
        System.out.println("Coche {marca = "+coche2.marca+",modelo = "+coche2.modelo+"}");

    }


}

