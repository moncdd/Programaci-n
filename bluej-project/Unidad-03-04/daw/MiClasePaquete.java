
package daw;

public class MiClasePaquete
{
    // Atributo
    private String stPrueba;
    
    // Constructor
    public MiClasePaquete()
    {
        this.stPrueba = "";
    }
    
    public MiClasePaquete(String p_stPrueba)
    {
        this.stPrueba = p_stPrueba;
    }
    
    // getter/setter
    public String getStPrueba()
    {
        return this.stPrueba;
    }
    
    public void setStPrueba(String p_stPrueba)
    {
        this.stPrueba = p_stPrueba;
    }
    
}
