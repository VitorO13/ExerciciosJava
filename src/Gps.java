public class Gps {

    private String idioma;
    private String rota;

    public Gps() {
        this.idioma = "Indefinido";
        this.rota = "Nenhuma rota definida";
    }

    public Gps(String rotaInicial) {
        this.idioma = "português"; 
        this.rota = rotaInicial;
    }

    public void setIdioma(String novoIdioma) {
        this.idioma = novoIdioma;
    }
    public void setRota(String novaRota) {
        this.rota = novaRota;
    }

    public void mostrar() {
        System.out.println("Idioma: " + this.idioma);
        System.out.println("Rota: " + this.rota);
      
    }
}


