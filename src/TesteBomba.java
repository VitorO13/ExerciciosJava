public class TesteBomba {
    public static void main(String[] args) {
        
        
        BombaDagua minhaBomba = new BombaDagua();

        System.out.println("Iniciando");

        minhaBomba.ligar(5);

      
        try {
            System.out.println("\n(Pausa de 2s antes do próximo teste...)\n");
            Thread.sleep(2000);
        } catch (InterruptedException e) { }

        System.out.println("segunda simulação");
        minhaBomba.ligar(3);
    }
}