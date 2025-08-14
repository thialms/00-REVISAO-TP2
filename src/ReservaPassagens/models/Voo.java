package ReservaPassagens.models;

public class Voo {

    private int numeroVoo;
    private String originCity;
    private String destinationCity;
    private int availableSeats;
    private String tipoViagem;
    private boolean pontosTuristicos;
    public Voo() {
    }

    public Voo(int numeroVoo, String originCity, String destinationCity, int availableSeats) {
        this.numeroVoo = numeroVoo;
        this.originCity = originCity;
        this.destinationCity = destinationCity;
        this.availableSeats = availableSeats;
    }

    public int getNumeroVoo() {
        return numeroVoo;
    }

    public void setNumeroVoo(int numeroVoo) {
        this.numeroVoo = numeroVoo;
    }

    public String getOriginCity() {
        return originCity;
    }

    public void setOriginCity(String originCity) {
        this.originCity = originCity;
    }

    public String getDestinationCity() {
        return destinationCity;
    }

    public void setDestinationCity(String destinationCity) {
        this.destinationCity = destinationCity;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public String getTipoViagem() {
        return tipoViagem;
    }

    public void setTipoViagem(String tipoViagem) {
        this.tipoViagem = tipoViagem;
    }

    public boolean isPontosTuristicos() {
        return pontosTuristicos;
    }

    public void setPontosTuristicos(boolean pontosTuristicos) {
        this.pontosTuristicos = pontosTuristicos;
    }

    @Override
    public String toString() {
        return "Voo{" +
                "numeroVoo=" + numeroVoo +
                ", originCity='" + originCity + '\'' +
                ", destinationCity='" + destinationCity + '\'' +
                ", availableSeats=" + availableSeats +
                '}';
    }
}
