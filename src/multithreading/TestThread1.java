package multithreading;

import java.io.IOException;

public class TestThread1 {

    public static void main(String[] args) {
        Compte compte =  new Compte(7,2,4,9);
        Thread t0,t1,t2,t3;
        ThreadGroup groupe = new ThreadGroup("neveux de Donal duck");
        t0 = new Thread1(groupe,"riri",compte,0,1);
        t1 = new Thread1(groupe, "fifi",compte,1,2);
        t2 = new Thread1(groupe, "loulou",compte,0,2);
        t3= new Thread1(groupe,"pixou",compte,0,3);

        System.out.println("compte avant de lancer les threads : \n" + compte);


        t0.start();
        t1.start();
        t2.start();
        t3.start();

        System.out.println("après l'arrêt des threads : \n"+compte);
    }
}
