import com.matheuscode.screenmatch.modelos.Filme;

public class Main {
    public static void main(String[] args) {
        Filme filme = new Filme();
        filme.setNomeFilme("Poor Things");
        filme.setAnoLancamento(2023);
        filme.setMovieDuration(141);

        filme.mostraDetalhes();
        filme.avalia(8);
        filme.avalia(5);
        filme.avalia(10);

        System.out.printf("%nA média de avaliacoes é de %.1f %nSeu total de avaliacoes é: %d %n", filme.mediaAvaliacoes(), filme.getTotalAvaliacoes());
    }
}