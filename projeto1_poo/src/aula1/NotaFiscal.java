package aula1;
import java.util.ArrayList;
import java.util.List;
public class NotaFiscal {
    public List<String> itens = new ArrayList<>();
    public List<Double> valorUnitario = new ArrayList<>();
    public Double valorTotal;
    private int limite = 5;

    public boolean adicionarItem(String item, Double valorUnitario) {
        if (this.itens.size() >= limite) {
            System.out.println("Atenção: A lista já atingiu o limite de " + limite + " itens. Item ignorado.");
            return false;
        }
        this.itens.add(item);
        this.valorUnitario.add(valorUnitario);
        return true;
    }

    public Double calcularValorTotal() {
        valorTotal = 0.0;
        for (Double valor : valorUnitario) {
            valorTotal += valor;
        }
        return valorTotal;
    }

    public void emitirTodosItens() {
        System.out.println("Itens da Nota Fiscal:");
        for (String item : itens) {
            System.out.println("- " + item);
        }
    }

    public List<String> getItens() {
        return itens;
    }
}
