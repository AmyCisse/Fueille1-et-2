public class Potentiel2 {

    // Produit récursif des chiffres
    public static int prodR(int n) {
        if (n < 10) return n;
        return (n % 10) * prodR(n / 10);
    }

    // Produit itératif des chiffres
    public static int prodI(int n) {
        int p = 1;
        while (n > 0) {
            p *= n % 10;
            n /= 10;
        }
        return p;
    }

    // Potentiel récursif
    public static int potR(int n) {
        if (n < 10) return 1;        // si un seul chiffre → profondeur = 1
        return 1 + potR(prodR(n));  // 1 étape + récursion
    }

    // Potentiel itératif
    public static int potI(int n) {
        int niveau = 1;
        while (n >= 10) {
            n = prodI(n);
            niveau++;
        }
        return niveau;
    }

    // Renvoie le potentiel maximal entre 0 et n
    public static int maxPot(int n) {
        int max = 0;
        for (int i = 0; i <= n; i++) {
            int p = potI(i);
            if (p > max) max = p;
        }
        return max;
    }

    // Programme principal de test
    public static void main(String[] args) {

        int n = 77;

        System.out.println("Produit récursif  : " + prodR(n));
        System.out.println("Produit itératif  : " + prodI(n));

        System.out.println("Potentiel récursif : " + potR(n));
        System.out.println("Potentiel itératif : " + potI(n));

        System.out.println("Max potentiel 0..1000 : " + maxPot(1000));
    }
}

