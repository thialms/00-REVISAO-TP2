package Restaurante.models;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private int numero;
    private List<ItemPedido> itens = new ArrayList<>();
    private double taxaEntrega;
    private Mesa mesa;

    public Pedido(){
    }

    public Pedido(int numero, List<ItemPedido> itens, double taxaEntrega) {
        this.numero = numero;
        this.itens = itens;
        this.taxaEntrega = taxaEntrega;
    }

    public Pedido(int numero, List<ItemPedido> itens, Mesa mesa) {
        this.numero = numero;
        this.itens = itens;
        verificarMesa(mesa);
        this.mesa = mesa;
    }

    public double calcularTotalPedido(){
        double total = 0;
        for (ItemPedido item : itens){
            total += (item.getPrecoUnitario() * item.getQtd());
        }
        return total + this.taxaEntrega;
    }

    public void adicionarItem(ItemPedido item){
        itens.add(item);
        System.out.println("Item adicionado com sucesso!");
    }

    public void removerItem(ItemPedido item){
        itens.remove(item);
        System.out.println("Item removido com sucesso!");
    }

    public void verificarMesa(Mesa mesa){
        if(!mesa.isOcupada()){
            mesa.setOcupada(true);
        } else {
            System.out.println("Mesa indisponível");
            return;
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "numero=" + numero +
                ", itens=" + itens +
                ", taxaEntrega=" + taxaEntrega +
                '}';
    }
}
