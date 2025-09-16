package multithreading;

public class Thread1 extends Thread{
    public Compte compte;
    int i,j;

    /**
     *
     * @param groupe
     * @param name
     * @param compte
     * @param i      tel que 0 <= i <= 2
     */
    public Thread1(ThreadGroup groupe, String name, Compte compte, int i,int j ){
        super(groupe,name);
        this.compte = compte;
        this.i = i;
        this.j = j;
    }

    @Override
    public void run() {
        int k = 0;
        try {
            while (k < 5){
                this.compte.tempo = this.compte.t[i];
                Thread.sleep(5); // si interrupt pdt le sleep il se réveille immédiatement et lève l'exception
                this.compte.t[i] = this.compte.t[j];
                this.compte.t[j] = this.compte.tempo;

                System.out.println(this.getName() + " accède au compte pour la " + k +"ème fois");
                System.out.println("après l'accès, " + this.compte);

                k++;
            }
        } catch (InterruptedException e) {
            /* Rien à faire */
        }
        System.out.println("Arrêt normal de : " + getName());
    }
}
