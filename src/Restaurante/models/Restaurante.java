package Restaurante.models;

import java.util.ArrayList;
import java.util.List;

public class Restaurante {

    private List<Pedido> pedidos;
    private List<Mesa> mesas = new ArrayList<>();

    public Restaurante(){
    }

    public Restaurante(List<Pedido> pedidos, List<Mesa> mesas) {
        this.pedidos = pedidos;
        this.mesas = mesas;
    }

    public void addPedido(Pedido pedido){
        pedidos.add(pedido);
        System.out.println("Pedido adicionado com sucesso!");
    }

    public void removePedido(Pedido pedido){
        pedidos.remove(pedido);
        System.out.println("Pedido removido com sucesso!");
    }

    public StringBuilder listPedidos(){
        StringBuilder sb = new StringBuilder();
        for (Pedido pedido : pedidos){
            sb.append(pedido);
            sb.append("\n");
        }
        return sb;
    }

    @Override
    public String toString() {
        return "Restaurante - " +
                "pedidos= " + pedidos +
                "mesas= " + mesas.size();
    }
}
