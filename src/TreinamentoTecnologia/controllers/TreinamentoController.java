package TreinamentoTecnologia.controllers;

import TreinamentoTecnologia.models.Aluno;
import TreinamentoTecnologia.models.Treinamento;

import java.util.List;

public class TreinamentoController extends Treinamento {

    public TreinamentoController(int id, String instructorName, String linguagemEnsinada, List<Aluno> alunos) {
        super(id, instructorName, linguagemEnsinada, alunos);
    }

    public void verificarDisponibilidade(){

    }

    public void definirCargaHoraria(int cargaHoraria){
        this.setCargaHoraria(cargaHoraria);
    }

    public void verificarUltimoTreinamento(Aluno aluno){

    }

    public double calcularMediaAlunos(){
        double media = 0.0;
        for (Aluno aluno : this.getAlunos()){
            media += aluno.getNotaFinal();
        }
        return media/this.getAlunos().size();
    }
}
