package ReservaPassagens.controllers;

import ReservaPassagens.models.Voo;

public class VooController extends Voo {

    public VooController() {}

    public VooController(int numeroVoo, String originCity, String destinationCity, int availableSeats) {
        super(numeroVoo, originCity, destinationCity, availableSeats);
    }

    public void realizarReserva(int qtdAssentos) {
        if (verificarDisponibilidade(qtdAssentos)) {
            this.setAvailableSeats(this.getAvailableSeats() - qtdAssentos);
            System.out.println("Assentos reservados com sucesso");
        } else {
            System.out.println("Nao ha assentos suficientes disponiveis");
        }
    }

    public boolean verificarDisponibilidade(int qtdAssentos){
        return qtdAssentos <= this.getAvailableSeats();
    }

    public void realizarPagamento(String tipoViagem, boolean pontosTuristicos){
        double valor = 0;
        if(tipoViagem.equals("IDA")){
            valor = 2500.00;
            if (pontosTuristicos){
                valor+=1500.00;
            }
            System.out.println("Valor total da viagem: " + valor);
        } else if (tipoViagem.equals("IDAEVOLTA")) {
                valor = 5000.00;
                if(pontosTuristicos){
                    valor+=1500.00;
                }
                System.out.println("Valor total da viagem: " + valor);
        } else {
            System.out.println("Tipo de viagem invalida");
        }

    }

    public String imprimirPassagem(){
        return "Numero do Voo: " + this.getNumeroVoo() + "\n"
                + "Saida: " + this.getOriginCity() + "\n"
                + "Chegada: " + this.getDestinationCity() + "\n"
                + "Quantidade de Assentos disponiveis: " + this.getAvailableSeats();

    }
}
