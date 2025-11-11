import java.util.ArrayList;
import java.util.Collections;

public class F1EnsembleDom {
    private ArrayList<F1Domino> ensemble;

    public F1EnsembleDom() {
        ensemble = new ArrayList<>();
    }

    public void add(F1Domino d) {
        ensemble.add(d);
    }

    public boolean isEmpty() {
        return ensemble.isEmpty();
    }

    public F1Domino remove() {
        if (!isEmpty()) {
            return ensemble.remove(ensemble.size() - 1);
        }
        return null;
    }

    public F1Domino remove(int i) {
        if (i >= 0 && i < ensemble.size()) {
            return ensemble.remove(i);
        }
        return null;
    }

    public void consTotal() {
        for (int i = 0; i <= 6; i++) {
            for (int j = i; j <= 6; j++) {
                ensemble.add(new F1Domino(i, j));
            }
        }
    }

    public int taille() {
        return ensemble.size();
    }

    public F1Domino getDom(int i) {
        if (i >= 0 && i < ensemble.size())
            return ensemble.get(i);
        return null;
    }

    public void melanger() {
        Collections.shuffle(ensemble);
    }

    @Override
    public String toString() {
        return ensemble.toString();
    }
}

