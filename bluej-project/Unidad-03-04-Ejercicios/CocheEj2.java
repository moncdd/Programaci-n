
public class CocheEj2 {
    //Atributos
    public String marca,modelo;
    public int velocidad;
    
    //Métodos constructores
    public CocheEj2() 
    {
        this.marca = "Desconocida";
        this.modelo = "Desconocido";
        this.velocidad = 0;
    }

    public CocheEj2(String p_marca, String p_modelo, int p_velocidad) 
    {
        this.marca = p_marca;
        this.modelo = p_modelo;
        this.velocidad = p_velocidad;
    }

    // Métodos getter
    public String getMarca()
    {
        return this.marca;
    }

    public String getModelo()
    {
        return this.modelo;
    }

    public int getVelocidad()
    {
        return this.velocidad;
    }

    // Métodos setter
    public void setMarca(String marca)
    {
        this.marca = marca;
    }
    
    public void setModelo(String modelo)
    {
        this.modelo = modelo;
    }
    
    public void setVelocidad(int velocidad)
    {
        this.velocidad = velocidad;
    }

    
    // Métodos
    public void acelera(int incremento)
    {
        // Condición, solo podemos usar velocidades positivas
        if(incremento>0)
        {
            // Los coches vienen limitados a máx 250km/h
            if((this.velocidad + incremento)<250)
                this.velocidad += incremento;
            else
                this.velocidad = 250;
        }
    }
    
    public void frena(int decremento)
    {
        if(decremento>0)
        {
            if((this.velocidad - decremento)>=0)
                this.velocidad -= decremento;
            else
                this.velocidad = 0;
        }
    }
   
    public static void main(String[] args) {
        
        //Creo dos objetos
        CocheEj2 coche1 = new CocheEj2();
        CocheEj2 coche2 = new CocheEj2("Lamborghini ","Aventador",0);
        
        // Imprimo....
        System.out.println("Coche {marca = "+coche1.marca+",modelo = "+coche1.modelo+",velocidad = "+coche1.velocidad+"}");
        System.out.println("Coche {marca = "+coche2.marca+",modelo = "+coche2.modelo+",velocidad = "+coche2.velocidad+"}");
        
        // Aceleramos
        coche1.acelera(35);
        coche2.acelera(320);
        System.out.println("Coche {marca = "+coche1.marca+",modelo = "+coche1.modelo+",velocidad = "+coche1.velocidad+"}");
        System.out.println("Coche {marca = "+coche2.marca+",modelo = "+coche2.modelo+",velocidad = "+coche2.velocidad+"}");
        
        // Frena
        coche1.frena(320);
        coche2.frena(35);
        System.out.println("Coche {marca = "+coche1.marca+",modelo = "+coche1.modelo+",velocidad = "+coche1.velocidad+"}");
        System.out.println("Coche {marca = "+coche2.marca+",modelo = "+coche2.modelo+",velocidad = "+coche2.velocidad+"}");

    }
}