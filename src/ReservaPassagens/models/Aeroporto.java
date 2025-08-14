package ReservaPassagens.models;

import java.util.ArrayList;
import java.util.List;

public class Aeroporto {

    private List<Voo> voos = new ArrayList<>();

    public List<Voo> getVoos() {
        return voos;
    }

    @Override
    public String toString() {
        return "Aeroporto{" +
                "voos=" + voos +
                '}';
    }
}


