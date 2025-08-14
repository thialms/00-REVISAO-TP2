package Restaurante.views;

import Restaurante.models.ItemPedido;
import Restaurante.models.Mesa;
import Restaurante.models.Pedido;
import Restaurante.models.Restaurante;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas mesas disponiveis no restaurante? ");
        int qtdMesas = sc.nextInt();

        List<Mesa> mesas = new ArrayList<>();

        for(int i=0; i<qtdMesas; i++){
            mesas.add(new Mesa(i));
        }

        List<ItemPedido> itens = new ArrayList<>();

        itens.add(new ItemPedido("Macarronada", 2, 23.99));

        List<Pedido> pedidos = new ArrayList<>();

        do{
            System.out.print("Voce deseja comprar delivery ou para mesa? (D/M)");
            char tipoPedido = sc.next().toUpperCase().charAt(0);

            if(tipoPedido == 'D'){
                System.out.print("Qual a taxa de entrega?");
                double taxaEntrega = sc.nextDouble();

                pedidos.add(new Pedido(1, itens, taxaEntrega));

                System.out.println("O pedido ficou: " + pedidos.get(0).calcularTotalPedido());
            } else if(tipoPedido == 'M'){
                System.out.print("Qual mesa voce deseja utilizar?");
                int mesaEScolhida = sc.nextInt();

                pedidos.add(new Pedido(2, itens, new Mesa(mesaEScolhida)));

                System.out.println("O pedido ficou: " + pedidos.get(0).calcularTotalPedido());
            } else {
                System.out.print("Tipo de pedido invalido!");
                return;
            }
        } while (pedidos.size() < 2);

        Restaurante restaurante = new Restaurante(pedidos, mesas);

        System.out.println(restaurante.listPedidos());

    }
}