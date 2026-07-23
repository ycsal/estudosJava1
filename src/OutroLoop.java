import java.util.Scanner;

public class OutroLoop {
    static void main() {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double notaFilme = 0;
        int qtdNotas = 0;

        while (notaFilme != -1) {
            System.out.println("De 0 a 10, que nota você dá para o filme ou -1 para encerrar");
            notaFilme = leitura.nextDouble();
            if (notaFilme != -1) {
                mediaAvaliacao += notaFilme;
                qtdNotas++;
            }
        }

        mediaAvaliacao /= qtdNotas;

        if (qtdNotas == 0){
            System.out.println("Nenhuma nota foi inserida.");
            mediaAvaliacao = 0;
        }

        System.out.println(String.format("Média de avaliações: %.1f", mediaAvaliacao));

    }
}
