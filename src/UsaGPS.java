public class UsaGPS {
public static void main(String[] args) {

        System.out.println("Teste 1: Usando o Construtor Default");
        Gps gps1 = new Gps();
        gps1.mostrar(); 
        System.out.println("\n... Definindo idioma e rota para o GPS 1 ...");
        gps1.setIdioma("inglês");
        gps1.setRota("1 Infinite Loop, Cupertino, CA");
        gps1.mostrar();
        System.out.println("\n----------------------------------------------");
        System.out.println("Teste 2: Usando o Construtor Customizado");
        Gps gps2 = new Gps("Av. Brasil, 500, Rio de Janeiro, RJ");
        gps2.mostrar();
        System.out.println("\n... Alterando a rota do GPS 2 ...");
        gps2.setRota("Praça da Sé, s/n, São Paulo, SP");
        gps2.mostrar();
    }
}


