package multithreading;

import java.util.Arrays;

public class Compte {
    public int [] t;
    public int tempo;
    public Compte(int a, int b, int c, int d){
        this.t = new int[]{a,b,c,d};
    }

    @Override
    public String toString() {
        return "Compte{" +
                "t=" + Arrays.toString(t) +
                '}';
    }
}
