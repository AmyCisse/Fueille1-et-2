public class AbrStatique {

    // -------- Structure d’un nœud --------
    static class Noeud {
        int val;
        int g;   // index du fils gauche
        int d;   // index du fils droit
    }

    // -------- Tableau représentant l’ABR --------
    private static Noeud[] TabAbr;
    private static int taille;

    // -------- Construction iterative --------
    public static void inserI(int[] t) {
        TabAbr = new Noeud[t.length];
        taille = 0;
        for (int v : t) inserIter(v);
    }

    private static void inserIter(int v) {
        Noeud n = new Noeud();
        n.val = v;
        n.g = n.d = -1;

        if (taille == 0) {
            TabAbr[0] = n;
            taille++;
            return;
        }

        int cur = 0;
        while (true) {
            if (v < TabAbr[cur].val) {
                if (TabAbr[cur].g == -1) {
                    TabAbr[cur].g = taille;
                    break;
                }
                cur = TabAbr[cur].g;
            } else {
                if (TabAbr[cur].d == -1) {
                    TabAbr[cur].d = taille;
                    break;
                }
                cur = TabAbr[cur].d;
            }
        }
        TabAbr[taille] = n;
        taille++;
    }

    // -------- Construction récursive --------
    public static void inserR(int[] t) {
        TabAbr = new Noeud[t.length];
        taille = 0;

        for (int v : t) {
            if (taille == 0) {
                TabAbr[0] = new Noeud();
                TabAbr[0].val = v;
                TabAbr[0].g = TabAbr[0].d = -1;
                taille++;
            } else {
                inserR(v, 0);
            }
        }
    }

    private static void inserR(int v, int racine) {
        if (v < TabAbr[racine].val) {
            if (TabAbr[racine].g == -1) {
                TabAbr[racine].g = taille;
                TabAbr[taille] = new Noeud();
                TabAbr[taille].val = v;
                TabAbr[taille].g = TabAbr[taille].d = -1;
                taille++;
            } else {
                inserR(v, TabAbr[racine].g);
            }
        } else {
            if (TabAbr[racine].d == -1) {
                TabAbr[racine].d = taille;
                TabAbr[taille] = new Noeud();
                TabAbr[taille].val = v;
                TabAbr[taille].g = TabAbr[taille].d = -1;
                taille++;
            } else {
                inserR(v, TabAbr[racine].d);
            }
        }
    }

    // -------- Affichage infixé --------
    public static void affichR(int racine) {
        if (racine == -1) return;
        affichR(TabAbr[racine].g);
        System.out.print(TabAbr[racine].val + " ");
        affichR(TabAbr[racine].d);
    }
}

