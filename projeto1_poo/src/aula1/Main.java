package aula1;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora(10.0, 5.0);
        
        Double resultado = calculadora.elevar();
        System.out.println(resultado);

        NotaAluno notaAluno = new NotaAluno (List.of(7.0f, 8.5f, 9.0f), "João");
        Float media = notaAluno.calcularMedia();
        System.out.println("Média do aluno " + notaAluno.getNomeAluno() + ": " + media);

        NotaFiscal notaFiscal = new NotaFiscal();
        notaFiscal.adicionarItem("Camiseta", 30.0);
        notaFiscal.adicionarItem("Calça", 70.0);
        notaFiscal.adicionarItem("Tênis", 120.0);
        notaFiscal.adicionarItem("Boné", 50.0);
        notaFiscal.adicionarItem("Meia", 10.0);
        notaFiscal.adicionarItem("Chapéu", 25.0);

        notaFiscal.emitirTodosItens();
        System.out.println("Valor Total: " + notaFiscal.calcularValorTotal());

        Funcionario funcionario = new Funcionario("Maria", "T.I.", 5000.0, "14/10/2003", "1111111111");
        System.out.println("Funcionário: " + funcionario.getNome());
        System.out.println("Departamento: " + funcionario.getDepartamento());
        System.out.println("Salário: " + funcionario.getSalario());

        funcionario.recebeAumento(100.0);
        System.out.println("Salário após aumento: " + funcionario.getSalario());
        System.out.println("Ganho Anual: " + funcionario.calculaGanhoAnual());
    }

}
