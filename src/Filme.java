public class Filme {
    String nomeFilme;
    short anoLancamento;
    boolean incluidoPlano;
    float somaAvaliacoes;
    short totalAvaliacoes;
    short movieDuration;

    void mostraDetalhes(){
        System.out.println("Nome do filme: " + nomeFilme);
        System.out.println("Ano de lancamento: " + anoLancamento);
    }

    void avalia(float nota){
        somaAvaliacoes += nota;
        totalAvaliacoes++;
    }

    float mediaAvaliacoes(){
        return  somaAvaliacoes / totalAvaliacoes;
    }
}
