public class PodCast extends Audio{
    private String host;
    private String convidado;
    private String tituloDoEpisodio;

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getConvidado() {
        return convidado;
    }

    public void setConvidado(String convidado) {
        this.convidado = convidado;
    }

    public String getTituloDoEpisodio() {
        return tituloDoEpisodio;
    }

    public void setTituloDoEpisodio(String tituloDoEpisodio) {
        this.tituloDoEpisodio = tituloDoEpisodio;
    }

    public void exibefichaTecnica(){
        System.out.println("Titulo do episodio: " + getTitulo());
        System.out.println("Convidado: " + getConvidado());
        System.out.println("Host: " + getHost());
        System.out.println("Duração em minutos: " + getDuracaoEmMinutos());
        System.out.println("Curtidas: " + getCurtidas());
        System.out.println("Reproduções: "+ getTotalDeReproducao());
        System.out.println("Classificação: " + getClassificacao());
    }

}
