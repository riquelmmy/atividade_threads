class Sapo extends Thread {
    private String nome;
    private int distanciaPercorrida = 0;
    private static final int DISTANCIA_TOTAL = 50;
    private static boolean corridaFinalizada = false;

    public Sapo(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {
        while (distanciaPercorrida < DISTANCIA_TOTAL && !corridaFinalizada) {
            int pulo = (int) (Math.random() * 5) + 1; // 1 a 5 metros
            distanciaPercorrida += pulo;

            if (distanciaPercorrida > DISTANCIA_TOTAL) {
                distanciaPercorrida = DISTANCIA_TOTAL;
            }

            System.out.println(nome + " pulou " + pulo + "m e está em " + distanciaPercorrida + "m");

            if (distanciaPercorrida >= DISTANCIA_TOTAL && !corridaFinalizada) {
                corridaFinalizada = true;
                System.out.println("\nVENCEDOR: " + nome + "!\n");
            }

            try {
                int tempo = (int) (Math.random() * 401) + 100; // 100 a 500 ms
                Thread.sleep(tempo);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class CorridaSapos {
    public static void main(String[] args) {
        Sapo sapo1 = new Sapo("Sapo 1");
        Sapo sapo2 = new Sapo("Sapo 2");
        Sapo sapo3 = new Sapo("Sapo 3");

        System.out.println("Iniciando corrida dos sapos...\n");

        sapo1.start();
        sapo2.start();
        sapo3.start();
    }
}