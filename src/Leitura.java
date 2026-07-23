import java.util.Scanner;

public class Leitura {
    static void main() {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite seu filme favorito");
        String filme = leitura.nextLine();
        System.out.println("Qual o ano de lançamento");
        int anoDeLancamento = leitura.nextInt();
        System.out.println("De 0 a 10, que nota você dá para o filme " + filme);
        double avaliacao = leitura.nextDouble();
        System.out.println(String.format("""
                Filme: %s
                Ano de lançamento: %d
                Nota de Avaliação (0 a 10): %.2f
                """, filme, anoDeLancamento, avaliacao));
    }
}
