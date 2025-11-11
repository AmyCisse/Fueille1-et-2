public class F1Domino {
    private int left;
    private int right;

    // Constructeur principal
    public F1Domino(int i, int j) {
        this.left = i;
        this.right = j;
    }

    // Constructeur par défaut [0,0]
    public F1Domino() {
        this(0, 0);
    }

    public int getLeft() {
        return left;
    }

    public int getRight() {
        return right;
    }

    // Vérifie si le domino est valide (0 à 6)
    public boolean isDomino() {
        return left >= 0 && left <= 6 && right >= 0 && right <= 6;
    }

    // Vérifie si le domino est double
    public boolean isDouble() {
        return left == right;
    }

    // Somme des points
    public int totalPoint() {
        return left + right;
    }

    // Inverse gauche/droite
    public void rotate() {
        int temp = left;
        left = right;
        right = temp;
    }

    @Override
    public String toString() {
        return "[" + left + ";" + right + "]";
    }

    // Comparaison pour la chaîne
    public int compareTo(F1Domino d) {
        if (this.left == d.getLeft())
            return -2;
        if (this.right == d.getLeft())
            return -1;
        if (this.left == d.getRight()) {
            this.rotate();
            return -1;
        }
        return 0;
    }
}

