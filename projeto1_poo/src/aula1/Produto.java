package aula1;

public class Produto {

    public String nome;
    public Double preco;
    public int codigo;
    public String cor;
    public int peso;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Double getPreco() {
        return preco;
    }
    public void setPreco(Double preco) {
        this.preco = preco;
    }
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }
    public int getPeso() {
        return peso;
    }
    public void setPeso(int peso) {
        this.peso = peso;
    }

    public void mostrarDescricao() {
        System.out.println("Cod:" + codigo + "Nome:" + nome + "R$:" + preco + "Cor:" + cor + "Peso:" + peso); 
    }

    public void verificarSeProdutoCaro() {
        if (preco >500) {
            System.out.println("Este produto é caro.");
        } else {
            System.out.println("Este produto é barato.");
        }
    }

}
