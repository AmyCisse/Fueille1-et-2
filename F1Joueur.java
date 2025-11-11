public class F1Joueur {
    private String name;
    private F1EnsembleDom jeu;

    public F1Joueur(String s) {
        name = s;
        jeu = new F1EnsembleDom();
    }

    public String getName() {
        return name;
    }

    public boolean gagne() {
        return jeu.isEmpty();
    }

    public int piocher(F1EnsembleDom pioche) {
        if (!pioche.isEmpty()) {
            jeu.add(pioche.remove());
            return 1;
        }
        return 0;
    }

    public void init(F1EnsembleDom pioche) {
        for (int i = 0; i < 7; i++) {
            piocher(pioche);
        }
    }

    public F1Domino choixPremierDom(F1ChaineDom cd) {
        for (int i = 0; i < jeu.taille(); i++) {
            F1Domino d = jeu.getDom(i);
            if (cd.jouable(d) != 0) {
                return jeu.remove(i);
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return name + " : " + jeu.toString();
    }
}

