package aula1;

public class Cliente {
    public String cpf;
    public String nome;
    public String email;
    public String endereco;
    public int idade;
    public String telefone;
    public String nacionalidade;

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
            verificarSeNomeInvalido();
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void verificarSeNomeInvalido() {
        if ((nome.length() < 3) || (nome.length() > 50)) {
            System.out.println("O nome deve conter entre 3 e 50 caracteres.");
        }
    }

    public boolean verificarNacionalidade(){
        return (nacionalidade.equals("Brasileira")) || (nacionalidade.equals("Brasileiro")) ? true : false;
    }

    public boolean verificarIdade(){
        return idade >= 18 ? true : false;
    }

    public String verificarSeClienteIdoso(){
        if (idade >= 65) {
            return "O cliente é idoso.";
        } else {
            return "O cliente não é idoso.";
        }
    }
}
