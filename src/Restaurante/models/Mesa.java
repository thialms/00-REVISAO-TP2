package Restaurante.models;

public class Mesa {

    private Pedido pedido;
    private int numeroMesa;
    private boolean ocupada = false;

    public Mesa(){
    }

    public Mesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }
}
