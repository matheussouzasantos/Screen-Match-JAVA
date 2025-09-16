package com.matheuscode.screenmatch.modelos;

public class Filme {
    private String nomeFilme;
    private int anoLancamento;
    private boolean incluidoPlano;
    private float somaAvaliacoes;
    private int totalAvaliacoes;
    private int movieDuration;

    public int getTotalAvaliacoes(){
        return totalAvaliacoes;
    }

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

    public void avalia(float nota){
        somaAvaliacoes += nota;
        totalAvaliacoes++;
    }

    public float mediaAvaliacoes(){
        return  somaAvaliacoes / totalAvaliacoes;
    }
}
