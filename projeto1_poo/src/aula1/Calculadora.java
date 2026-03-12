package aula1;

public class Calculadora {
    public Double num1;
    public Double num2;
    public Double num3;
    public Double cal = 1.0;
    public String[] operacao = new String[1000];
    public int ind;

    

    public Double somar () {
        operacao[ind] = "soma";
        ind++;
        return num1 + num2;
    }
    public Double subtrair () {
        operacao[ind] = "subtração";
        ind++;
        return num1 - num2;
    }
    public Double multiplicar () {
        operacao[ind] = "multiplicação";
        ind++;
        return num1 * num2;
    }
    public Double dividir () {
        operacao[ind] = "divisão";
        ind++;
        return num1 / num2;
    }
    public Double elevar () {
        operacao[ind] = "potenciação";
        ind++;
        num3 = num1;
        do { 
            num3 = (num3*num1);
            System.out.println(num3);
            cal++;
        } while (!cal.equals(num2));
        return num3;
    }
    public Calculadora(Double num1, Double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }
    public Double getNum1() {
        return num1;
    }
    public void setNum1(Double num1) {
        this.num1 = num1;
    }
    public Double getNum2() {
        return num2;
    }
    public void setNum2(Double num2) {
        this.num2 = num2;
    }
    public String[] getOperacao() {
        return operacao;
    }
    public void setOperacao(String[] operacao) {
        this.operacao = operacao;
    }
}
