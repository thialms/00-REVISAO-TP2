package TreinamentoTecnologia.models;

import java.util.List;

public class TreinamentoOnline extends Treinamento{

    private String linkAcesso;

    public TreinamentoOnline(){}

    public TreinamentoOnline(int id, String instructorName, String linguagemEnsinada, List<Aluno> alunos, String linkAcesso) {
        super(id, instructorName, linguagemEnsinada, alunos);
        this.linkAcesso = linkAcesso;
    }

    public String getLinkAcesso() {
        return linkAcesso;
    }

    public void setLinkAcesso(String linkAcesso) {
        this.linkAcesso = linkAcesso;
    }
}
