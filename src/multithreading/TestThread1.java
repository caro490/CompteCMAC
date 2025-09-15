package multithreading;

import java.io.IOException;

public class TestThread1 {
    public static void main(String[] args) {
        Compte compte =  new Compte();
        Thread t0,t1,t2;
        ThreadGroup groupe = new ThreadGroup("neveux de Donal duck");
        t0 = new Thread1(groupe,"riri",compte,0);
        t1 = new Thread1(groupe, "fifi",compte,1);
        t2 = new Thread1(groupe, "loulou",compte,2);

        System.out.println("avant de lancer les threads");


        t0.start();
        t1.start();
        t2.start();
        

        int c;

        try {
            c = System.in.read();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        groupe.interrupt();

            try {
                t0.join(); // main est bloqué en attendant que t0 s'arrête
                t1.join();
                t2.join();
            } catch (InterruptedException ex) {
                /* Rien à faire, on a arrête le main pdt l'attente d'un join */
                // On arrive ici si on a demandé à main de s'interrompre alors que main est bloqué à cause d'un join
            }


            System.out.println("après l'arrêt des threads");
    }
}
