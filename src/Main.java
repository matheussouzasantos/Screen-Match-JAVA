public class Main {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.nomeFilme = "Poor Things";
        meuFilme.anoLancamento = 2023;
        meuFilme.movieDuration = 141;

        meuFilme.mostraDetalhes();
        meuFilme.avalia(8);
        meuFilme.avalia(5);
        meuFilme.avalia(10);

        System.out.println("A média de avaliacoes de " + meuFilme.nomeFilme + " é de " + meuFilme.mediaAvaliacoes());

    }
}