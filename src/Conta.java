
public class Conta {

    
    private int numero;
    private String nomeTitular;
    private double saldo;

    public Conta(int numero, String nomeTitular, double saldoInicial) {
        this.numero = numero;
        this.nomeTitular = nomeTitular;
        this.saldo = saldoInicial; 
    }
        
  
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor; 
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Erro: O valor do depósito deve ser positivo.");
        }
    }

   
    public void sacar(double valor) {
        if (valor > 0) {
            if (valor <= saldo) {
                saldo -= valor; 
                System.out.println("Saque de R$" + valor + " realizado com sucesso.");
            } else {
                System.out.println("Erro: Saldo insuficiente para realizar o saque.");
            }
        } else {
            System.out.println("Erro: O valor do saque deve ser positivo.");
        }
    }

 
    public void exibirDados() {
        System.out.println("---------------------------------");
        System.out.println("DADOS DA CONTA");
        System.out.println("Titular: " + this.nomeTitular);
        System.out.println("Número: " + this.numero);     
        System.out.println("Saldo Atual: R$" + String.format("%.2f", this.saldo));
        System.out.println("---------------------------------");
    }
    
  
    public String getNomeTitular() {
        return this.nomeTitular;
    }

    public double getSaldo() {
        return this.saldo;
    }
    
}