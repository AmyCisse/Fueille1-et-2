public class TestAbrStatique {

    public static void main(String[] args) {

        int[] tab = {20, 10, 45, 30, 5, 15};

        System.out.println("----- Insertion récursive -----");
        AbrStatique.inserR(tab);
        AbrStatique.affichR(0);

        System.out.println("\n\n----- Insertion itérative -----");
        AbrStatique.inserI(tab);
        AbrStatique.affichR(0);
    }
}
