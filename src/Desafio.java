import java.util.Scanner;

public class Desafio {
    static void main() {
        int opcao;
        boolean exec = true;
        double saldoAtual = 2500;
        Scanner leitura = new Scanner(System.in);
        System.out.println(String.format("""
                *************************************
                Dados iniciais do cliente
                Nome:               Yasmin Salgado
                Tipo de conta:      Corrente
                Saldo inicial:      R$ %.2f
                *************************************
                """, saldoAtual));

        while (exec) {
            System.out.println("""
                    
                    Operações
                    
                    1 - Consultar saldo
                    2 - Receber valor
                    3 - Transferir valor
                    4 - Sair
                    
                    Digite a opção desejada:""");
            opcao = leitura.nextInt();

            switch(opcao) {
                case 1:
                    System.out.println(String.format("O saldo atual é R$ %.2f", saldoAtual));
                    break;
                case 2:
                    System.out.println("Informe o valor a receber: ");
                    double valorReceber = leitura.nextDouble();
                    saldoAtual += valorReceber;
                    System.out.println(String.format("O saldo atualizado é de R$ %.2f", saldoAtual));
                    break;
                case 3:
                    System.out.println("Informe o valor a ser transferido: ");
                    double valorTransferir = leitura.nextDouble();
                    if (valorTransferir <= saldoAtual){
                        saldoAtual -= valorTransferir;
                        System.out.println(String.format("O saldo atualizado é de R$ %.2f", saldoAtual));
                    }else{
                        System.out.println("Saldo insuficiente.");
                    }
                    break;
                case 4:
                    System.out.println("Programa encerrado!");
                    exec = false;
                    break;
                default:
                    System.out.println("Opção inválida. Escolha um número entre 1 e 4.");
                    break;
            }
        }
    }
}
