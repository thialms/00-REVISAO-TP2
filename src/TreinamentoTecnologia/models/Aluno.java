package TreinamentoTecnologia.models;

public class Aluno {

    private String name;
    private double notaFinal;

    public Aluno(){
    }

    public Aluno(String name, double notaFinal) {
        this.name = name;
        this.notaFinal = notaFinal;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }
}
