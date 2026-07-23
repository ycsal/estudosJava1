import java.util.Scanner;

public class Loop {
    static void main() {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double notaFilme = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("De 0 a 10, que nota você dá para o filme ");
            notaFilme = leitura.nextDouble();
            mediaAvaliacao += notaFilme;
        }

        mediaAvaliacao /= 3;

        System.out.println(String.format("Média de avaliações: %.1f", mediaAvaliacao));

    }
}
