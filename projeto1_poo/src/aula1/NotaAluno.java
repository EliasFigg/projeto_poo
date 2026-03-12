package aula1;
import java.util.ArrayList;
import java.util.List;
public class NotaAluno {
    public List<Float> Notas = new ArrayList<>();
    public String nomeAluno;

    public List<Float> getNotas() {
        return Notas;
    }
    public void setNotas(List<Float> notas) {
        Notas = notas;
    }
    public String getNomeAluno() {
        return nomeAluno;
    }
    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }
    public NotaAluno(List<Float> notas, String nomeAluno) {
        Notas = notas;
        this.nomeAluno = nomeAluno;
    }

    public Float calcularMedia() {
        Float soma = 0.0f;
        for (Float nota : Notas) {
            soma += nota;
        }
        return soma / Notas.size();
    }
    

}
