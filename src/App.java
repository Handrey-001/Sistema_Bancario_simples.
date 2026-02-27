
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        
        String nome;
        double deposito;
        double saque;
        int opcao;

        System.out.print("Digita o nome do titulo: ");
        nome = sc.nextLine();

        ContaBancaria contaBancaria = new ContaBancaria(nome);

        


        do {
            System.out.println("\n === MENU PRINCIPAL ===");
            System.out.println("1 - DEPÓSITAR");
            System.out.println("2 - SACAR");
            System.out.println("3 - VER SALDO");
            System.out.println("4 - SAIR");
            System.out.println("Escolha uma Opção");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para Depósitar: ");
                    deposito = sc.nextDouble();
                    contaBancaria.depositar(deposito);
                    break;

                case 2:
                    System.out.print("Digita o valor para sacar: ");
                    saque = sc.nextDouble();
                    contaBancaria.sacar(saque);
                    break;

                case 3:
                    contaBancaria.exibirSaldo();
                    break;

                case 4:
                    System.out.println("Encerrado Sistema!");
                    break;

                default:
                System.out.println("Opção inválida!");

            }


        }  while(opcao != 4);
        
        sc.close();

    }
}
