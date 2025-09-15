package multithreading;

public class Thread1 extends Thread{
    public Compte compte;
    int i;

    /**
     *
     * @param groupe
     * @param name
     * @param compte
     * @param i      tel que 0 <= i <= 2
     */
    public Thread1(ThreadGroup groupe, String name, Compte compte, int i){
        super(groupe,name);
        this.compte = compte;
        this.i = i;

    }

    @Override
    public void run() {
        int j = 0;
        try {
            while (!this.isInterrupted()){
                this.compte.t[i]++;
                System.out.println(this.getName() + " accède au compte pour la " + j +"ème fois");
                System.out.println("après l'accès, " + this.compte);
                Thread.sleep(5); // si interrupt pdt le sleep il se réveille immédiatement et lève l'exception
                j++;
            }
        } catch (InterruptedException e) {
            /* Rien à faire */
        }
        System.out.println("Arrêt normal de : " + getName());
    }
}
