package Restaurante.models;

public class ItemPedido {

    private String nomeDoPrato;
    private int qtd;
    private double precoUnitario;

    public ItemPedido(){
    }

    public ItemPedido(String nomeDoPrato, int qtd, double precoUnitario) {
        this.nomeDoPrato = nomeDoPrato;
        this.qtd = qtd;
        this.precoUnitario = precoUnitario;
    }

    public String getNomeDoPrato() {
        return nomeDoPrato;
    }

    public void setNomeDoPrato(String nomeDoPrato) {
        this.nomeDoPrato = nomeDoPrato;
    }

    public int getQtd() {
        return qtd;
    }

    public void setQtd(int qtd) {
        this.qtd = qtd;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    @Override
    public String toString() {
        return "ItemPedido{" +
                "nomeDoPrato='" + nomeDoPrato + '\'' +
                ", qtd=" + qtd +
                ", precoUnitario=" + precoUnitario +
                '}';
    }
}
