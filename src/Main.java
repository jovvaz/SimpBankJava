import java.util.Scanner; 
public class Main {

    public static void main(String[] args) {
       
        Conta minhaConta = new Conta(1234, "Joao Victor Vaz", 1000.00);

       
        Scanner scanner = new Scanner(System.in);

        int opcao; 
        
        do {
            
            System.out.println("\n--- BANCO DIGITAL ---");
            System.out.println("Titular: " + minhaConta.getNomeTitular());
            System.out.println("Saldo Atual: R$" + String.format("%.2f", minhaConta.getSaldo()));
            System.out.println("---------------------");
            System.out.println("Escolha uma operacao:");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver Dados da Conta");
            System.out.println("0 - Sair");
            System.out.print("Digite a opcao desejada: ");

           
            opcao = scanner.nextInt();

           
            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para depósito: ");
                    double valorDeposito = scanner.nextDouble();
                    minhaConta.depositar(valorDeposito);
                    break; 
                case 2:
                    System.out.print("Digite o valor para saque: ");
                    double valorSaque = scanner.nextDouble();
                    minhaConta.sacar(valorSaque);
                    break;

                case 3:
                    minhaConta.exibirDados();
                    break;
                
                case 0:
                    System.out.println("Obrigado por utilizar nosso banco. Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Por favor, tente novamente.");
                    break;
            }

        } while (opcao != 0);

       
        scanner.close();
    }
}