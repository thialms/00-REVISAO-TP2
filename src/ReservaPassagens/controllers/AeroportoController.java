package ReservaPassagens.controllers;

import ReservaPassagens.models.Aeroporto;
import ReservaPassagens.models.Voo;

public class AeroportoController extends Aeroporto {

    public AeroportoController() {
    }

    public void addVoo(Voo voo){
        getVoos().add(voo);
    }

    public void removeVoo(Voo voo){
        getVoos().remove(voo);
    }

    public Voo searchVoo(int numeroVoo){
        for(Voo voo : getVoos()){
            if(voo.getNumeroVoo() == numeroVoo){
                return voo;
            }
        }
        return null;
    }

    public StringBuilder listVoos(){
        StringBuilder sb = new StringBuilder();
        sb.append("Lista dos Voos: ");
        sb.append("\n");
        for (Voo voo: getVoos()){
            sb.append(voo);
            sb.append("\n");
        }
        return sb;
    }

}
