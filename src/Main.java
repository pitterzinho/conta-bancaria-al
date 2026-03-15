import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int entradaDoUsuario;
        double valorInicial;
        double valorSoma;
        double valorDiminui;
        valorInicial = 2500;

        while (true) {

            System.out.println("""
                    
                        ***********************
                        Dados iniciais do cliente:
                        Nome: Evilyn Victoria
                        Tipo conta: Corrente
                        Saldo atual: R$ %.2f
                        ***********************
                    """.formatted(valorInicial));

            System.out.println("""
                    
                        Operações
                    
                        1- Consultar saldos
                        2- Receber valor
                        3- Transferir valor
                        4- Sair
                    
                        Digite a opção desejada:
                    """);

            entradaDoUsuario = scanner.nextInt();

            if (entradaDoUsuario == 1) {

                System.out.println("Saldo atual: R$" + valorInicial);

            } else if (entradaDoUsuario == 2) {
                System.out.println("Informe o valor a receber: R$");
                valorSoma = scanner.nextDouble();
                valorInicial += valorSoma;
                System.out.println("Saldo atualizado: R$" + valorInicial);

            } else if (entradaDoUsuario == 3) {
                System.out.println("Informe o valor que deseja transferir: R$");
                valorDiminui = scanner.nextDouble();
                if (valorDiminui >= valorInicial) {
                    System.out.println("Não há saldo suficiente para fazer essa transferência.");
                } else {
                    valorInicial -= valorDiminui;
                    System.out.println("Saldo atualizado: R$" + valorInicial);
                }
            } else {
                if (entradaDoUsuario == 4) {
                    break;
                } else {
                    System.out.println("Opção inválida");
                }

            }

        }
    }
}