package TreinamentoTecnologia.models;

import java.util.List;

public class TreinamentoPresencial extends Treinamento{

    private String local;

    public TreinamentoPresencial(){}

    public TreinamentoPresencial(int id, String instructorName, String linguagemEnsinada, List<Aluno> alunos, String local) {
        super(id, instructorName, linguagemEnsinada, alunos);
        this.local = local;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }
}
