package ReservaPassagens.views;

import ReservaPassagens.controllers.AeroportoController;
import ReservaPassagens.controllers.VooController;

public class Main {

    public static void main(String[] args) {

        VooController vooController = new VooController(1, "Brasil", "USA", 15);
        VooController vooController1 = new VooController(2, "Brasil", "Franca", 7);

        vooController.realizarReserva(5);
        vooController1.realizarReserva(8);
        System.out.println();
        System.out.println(vooController.imprimirPassagem());
        System.out.println();
        vooController1.realizarPagamento("IDAEVOLTA", true);

        AeroportoController aeroportoController = new AeroportoController();

        aeroportoController.addVoo(vooController);
        aeroportoController.addVoo(vooController1);
        System.out.println(aeroportoController.listVoos());

    }
}
