public class MiNumero 
{
    //Atributos
    private int miNumero;

    //Método constructor
    public MiNumero(int miNumero) {
        this.miNumero = miNumero;
    }

    //Métodos getter/setter
    public int getMiNumero() {
        return this.miNumero;
    }

    public void setMiNumero(int miNumero) {
        this.miNumero = miNumero;
    }

    //Métodos
    public int doble(){
        return 2*this.miNumero;
    }

    public int triple(){
        return 3*this.miNumero;
    }

    //Métodos
    public int cuadruple(){
        return 4*this.miNumero;
    }
}


