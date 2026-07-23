public class Main {
    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match!");
        String nomeFilme = "Top Gun Maverick";

        int anoDeLancamento =2022;
        System.out.println("Ano de lançamento: " + anoDeLancamento);

        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;

        //Media calculada por notas recebidas.
        double media = (9.8 + 6.3) / 2;
        System.out.println(media);
        String sinopse = """
                Filme: %s
                filme de aventura com galã dos anos 80
                Muito bom
                Ano de lançamento: %d
                """. formatted(nomeFilme, anoDeLancamento);
        System.out.println(sinopse);

        int classificacao = (int) (media/2);
        System.out.println(classificacao);
    }
}