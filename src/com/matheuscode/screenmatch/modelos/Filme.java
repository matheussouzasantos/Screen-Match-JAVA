public class Filme {
    String nomeFilme;
    short anoLancamento;
    boolean incluidoPlano;
    float somaAvaliacoes;
    short totalAvaliacoes;
    short movieDuration;

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public boolean isIncluidoPlano() {
        return incluidoPlano;
    }

    public int getMovieDuration() {
        return movieDuration;
    }

    public void setNomeFilme(String nomeFilme){
        this.nomeFilme = nomeFilme;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public void setIncluidoPlano(boolean incluidoPlano) {
        this.incluidoPlano = incluidoPlano;
    }

    public void setMovieDuration(int movieDuration) {
        this.movieDuration = movieDuration;
    }

    public void mostraDetalhes(){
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
