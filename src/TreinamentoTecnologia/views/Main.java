package TreinamentoTecnologia.views;

import TreinamentoTecnologia.controllers.TreinamentoController;
import TreinamentoTecnologia.models.Aluno;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Aluno> alunos = new ArrayList<>();
        alunos.add(new Aluno("Thiago", 10.0));
        alunos.add(new Aluno("Levi", 10.0));
        alunos.add(new Aluno("Gabriel", 10.0));

        TreinamentoController treinamento = new TreinamentoController(1, "Alessandro", "Java", alunos);

        System.out.println("A media de notas no Treinamento foi: " + treinamento.calcularMediaAlunos());
    }

}
