import java.util.LinkedList;

public class F1ChaineDom {
    private LinkedList<F1Domino> chaine;

    public F1ChaineDom(F1Domino d) {
        chaine = new LinkedList<>();
        chaine.add(d);
    }

    public int left() {
        return chaine.getFirst().getLeft();
    }

    public int right() {
        return chaine.getLast().getRight();
    }

    public int jouable(F1Domino d) {
        if (d.compareTo(chaine.getFirst()) == -1)
            return -1; // jouable à gauche
        if (d.compareTo(chaine.getLast()) == -1)
            return 1; // jouable à droite
        return 0; // pas jouable
    }

    public void addLeft(F1Domino d) {
        if (d.getRight() != left()) {
            d.rotate();
        }
        chaine.addFirst(d);
    }

    public void addRight(F1Domino d) {
        if (d.getLeft() != right()) {
            d.rotate();
        }
        chaine.addLast(d);
    }

    @Override
    public String toString() {
        return chaine.toString();
    }
}

