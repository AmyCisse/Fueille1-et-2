public class F1Partie {
    private F1EnsembleDom pioche;
    private F1Joueur[] jr;
    private F1ChaineDom cd;

    public F1Partie(String nomA, String nomB) {
        pioche = new F1EnsembleDom();
        pioche.consTotal();
        pioche.melanger();

        jr = new F1Joueur[2];
        jr[0] = new F1Joueur(nomA);
        jr[1] = new F1Joueur(nomB);

        jr[0].init(pioche);
        jr[1].init(pioche);

        F1Domino d = jr[0].choixPremierDom(new F1ChaineDom(new F1Domino(0,0)));
        if (d != null)
            cd = new F1ChaineDom(d);
        else
            cd = new F1ChaineDom(new F1Domino(0,0));
    }

    @Override
    public String toString() {
        return "Pioche : " + pioche + "\n" +
                jr[0] + "\n" +
                jr[1] + "\n" +
                "Chaîne sur table : " + cd;
    }

    public int unTour(int i) {
        F1Joueur j = jr[i];
          F1Domino d = j.choixPremierDom(cd);
        if (d != null) {
            if (cd.jouable(d) == -1) cd.addLeft(d);
            else cd.addRight(d);
            if (j.gagne()) return 2;
            return 1;
        } else {
            if (!pioche.isEmpty()) {
                j.piocher(pioche);
                return 0;
            }
        }
        return 0;
    }

    public void partieDomino() {
        int tour = 0;
        while (true) {
            int res = unTour(tour % 2);
            System.out.println("Après le tour de " + jr[tour % 2].getName() + " :\n" + this);
            if (res == 2) {
                System.out.println(jr[tour % 2].getName() + " a gagné !");
                break;
            }
            tour++;
        }
    }

    public static void main(String[] args) {
        F1Partie p = new F1Partie("Martine", "Robert");
        System.out.println(p);
        p.partieDomino();
    }
}

