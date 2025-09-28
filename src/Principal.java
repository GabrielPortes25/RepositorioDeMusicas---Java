public class Principal {
    public static void main(String[] args) {
        //Instanciando a musica Menina de Ipanema
        Musica garotaIpanema = new Musica();
        System.out.println("=============================================================");
        garotaIpanema.setTitulo("Garota de Ipanema");
        garotaIpanema.setCantor("Tom Jobim");
        garotaIpanema.setAlbum("Indefinido!");
        garotaIpanema.setGenero("Bossa nova, Jazz, Samba");
        garotaIpanema.setDuracaoEmMinutos(5.21);

        garotaIpanema.exibeFichaTecnica();
        //Utilizando o metodo Curtir
        garotaIpanema.curte();
        garotaIpanema.curte();
        garotaIpanema.curte();
        garotaIpanema.curte();
        garotaIpanema.curte();
        garotaIpanema.curte();
        garotaIpanema.curte();
        garotaIpanema.curte();
        garotaIpanema.curte();
        System.out.println("Curtidas: "+ garotaIpanema.getCurtidas());
        //Utilizando o metodo Reproduzir
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        garotaIpanema.reproduz();
        System.out.println("Reproduções: " + garotaIpanema.getTotalDeReproducao());

        System.out.println("classificaçao: " + garotaIpanema.getClassificacao() + " Estrelas");
        System.out.println("=============================================================");

        PodCast flowPodcast = new PodCast();
        flowPodcast.setTitulo("Flow Podcast: Dominio das IAS! - Fábio Akita");
        flowPodcast.setConvidado("Fábio Akita");
        flowPodcast.setHost("Igor3k");
        flowPodcast.setDuracaoEmMinutos(190.2);

        flowPodcast.reproduz();
        flowPodcast.reproduz();
        flowPodcast.reproduz();
        flowPodcast.reproduz();
        flowPodcast.reproduz();
        flowPodcast.reproduz();

        flowPodcast.curte();
        flowPodcast.curte();
        flowPodcast.curte();
        flowPodcast.curte();
        flowPodcast.curte();
        System.out.println("=============================================================");
        flowPodcast.exibefichaTecnica();
        System.out.println("=============================================================");

    }


}
