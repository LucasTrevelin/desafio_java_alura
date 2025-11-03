import java.util.Scanner;

public class Challenge {
    enum Operation {
        ADDITION,
        EXTRACTION
    }
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        String name;
        String password;
        double balance = 0;
        int actionOption = 0;
        double transferModule = 0;


        System.out.println("Por favor, digite o nome do usuário completo");
        name = reader.nextLine();
        System.out.println("agora digite sua senha de 6 digitos");
        password = reader.nextLine();
        System.out.println("Usuário logado, com sucesso!");
        String printHeader = "***********************************";


        System.out.println();
        System.out.println(printHeader);
        System.out.println("Nome: " + name );
        System.out.println("Tipo conta: Corrente");
        System.out.println("Saldo inicial: " + balance);
        System.out.println(printHeader);
        System.out.println();


        while (actionOption != 4){
            System.out.println("*** Digite sua opção ***");
            System.out.println("""
                1 - Consultar saldos
                2 - Receber valor
                3 - Transferir valor 
                4 - Sair
                """);

            actionOption = reader.nextInt();
            System.out.println("\nVocê selecionou: " + actionOption);
            if (actionOption == 4){
                System.out.println("\nByteBank agradece sua preferência, tenha um bom dia!");
            }

            else if (actionOption == 1){
                System.out.println("\nseu saldo atual é de: " + balance);
            }

            else if (actionOption == 2){
                System.out.println("\nDigite o valor a receber:\n");
                transferModule = reader.nextDouble();
                reader.nextLine();
                balance = updateBalance(transferModule, balance, Operation.ADDITION);
            }

            else if (actionOption == 3) {
                System.out.println("\nDigite o valor a transferir:\n");
                transferModule = reader.nextDouble();
                reader.nextLine();
                balance = updateBalance(transferModule, balance, Operation.EXTRACTION);
            } else {
                System.out.println("\nOpção inválida !");
            }
        }
    }

    static double updateBalance(double value, double balance, Operation operation){
        switch (operation){
            case ADDITION:
                balance += value;
                System.out.println("\nValor recebido com sucesso!");
                break;
            case EXTRACTION:
                if (balance >= value) {
                    balance -= value;
                    System.out.println("\n Transferência feita com sucesso!");
                    break;
                } else {
                    System.out.println("\nSaldo Insuficiente para esta operação!");
                }
                break;
        }
        return balance;
    };

}
