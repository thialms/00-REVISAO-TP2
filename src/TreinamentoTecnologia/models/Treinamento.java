package TreinamentoTecnologia.models;

import java.util.ArrayList;
import java.util.List;

public class Treinamento {

    private int id;
    private String instructorName;
    private String linguagemEnsinada;
    private List<Aluno> alunos = new ArrayList<>();
    private int cargaHoraria;

    public Treinamento(){}

    public Treinamento(int id, String instructorName, String linguagemEnsinada, List<Aluno> alunos) {
        this.id = id;
        this.instructorName = instructorName;
        this.linguagemEnsinada = linguagemEnsinada;
        this.alunos = alunos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public String getLinguagemEnsinada() {
        return linguagemEnsinada;
    }

    public void setLinguagemEnsinada(String linguagemEnsinada) {
        this.linguagemEnsinada = linguagemEnsinada;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}
