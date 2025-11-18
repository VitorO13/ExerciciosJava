public class BombaDagua {

    private boolean status;

    
    public BombaDagua() {
        this.status = false;
    }

  
    public void ligar(int segundos) { 
        if (this.status) {
            System.out.println("A bomba em operação.");
            return;
        }

        this.status = true;
        System.out.println("Bomba LIGADA. Tempo de operação: " + segundos + " segundos.");

        try {
        
            for (int i = segundos; i > 0; i--) {
                System.out.println("...tempo restante: " + i + "s");

                Thread.sleep(1000); 
            }

        } catch (InterruptedException e) {
         
            System.out.println("Operação interrompida inesperadamente.");
        }

       
        System.out.println("Tempo esgotado.");
        this.desligar();
    }

  
    public void desligar() {
       
        if (this.status) {
            System.out.println("Bomba DESLIGADA.");
        }
        this.status = false;
    }
}