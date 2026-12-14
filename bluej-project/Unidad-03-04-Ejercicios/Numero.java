public class Numero 
{
    //Atributos 
    private int numero;

    //Métodos constructores
    public Numero() {
        this.numero = 0;
    }

    public Numero(int p_numero) {
        this.numero = p_numero;
    }

    //Métodos getter/setter
    public int getValor() {
        return this.numero;
    }

    public int getDoble() {
        return this.numero * 2;
    }

    public int getTriple() {
        return this.numero * 3;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    //Métodos
    public void aniade (int p_num) { 
        this.numero += p_num;
    }

    public void resta (int p_num) { 
        this.numero -= p_num;
    }

    public void aleatorio(int min, int max){
        this.numero = min+(int)(Math.random()*max+0.5);
    }

    //Método toString()
    @Override
    public String toString() {
        return "Numero {" +
            " numero = " + this.numero + "}";
    }

}