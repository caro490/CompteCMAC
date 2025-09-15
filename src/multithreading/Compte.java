package multithreading;

import java.util.Arrays;

public class Compte {
    public int [] t;
    public Compte(){
        this.t = new int[]{0, 0, 0};
    }

    @Override
    public String toString() {
        return "Compte{" +
                "t=" + Arrays.toString(t) +
                '}';
    }
}
