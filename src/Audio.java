public class Audio {
    private String titulo;
    private double duracaoEmMinutos;
    private int totalDeReproducao;
    private int curtidas;
    private int classificacao;

    public int getTotalDeReproducao() {
        return totalDeReproducao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public int getClassificacao() {
        classificacao = curtidas;
        if(classificacao <= 2){
            return 1;
        }else if (classificacao > 2 && classificacao <= 4){
            return 2;
        }else if (classificacao > 4 && classificacao <= 6){
            return 3;
        }else if (classificacao > 6 && classificacao <= 8){
            return 4;
        }else{
            return 5;
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setDuracaoEmMinutos(double duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void curte(){
        this.curtidas++;
    }

    public void reproduz(){
        this.totalDeReproducao++;
    }

}
