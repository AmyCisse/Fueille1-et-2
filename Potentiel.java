public class Potentiel {

    // (c) Produit récursif
    public static int prodR(int n) {
        if (n < 10) return n;
        return (n % 10) * prodR(n / 10);
    }

    // (d) Produit itératif
    public static int prodI(int n) {
        int p = 1;
        while (n > 0) {
            p *= n % 10;
            n /= 10;
        }
        return p;
    }

    // Programme principal pour tester
    public static void main(String[] args) {
        int n = 77;

        System.out.println("Produit récursif  : " + prodR(n));
        System.out.println("Produit itératif  : " + prodI(n));
    }
}

