public class TestEnsA {
    public static void main(String[] args) {
        // Création de quelques ensembles
        EnsA e1 = new EnsA();
        EnsA e2 = new EnsA();

        // Ajout d'éléments
        e1.add(1);
        e1.add(2);
        e1.add(3);

        e2.add(2);
        e2.add(3);
        e2.add(4);

        // Affichage des ensembles
        System.out.println("Ensemble e1 : " + e1);
        System.out.println("Ensemble e2 : " + e2);

        // Test de union
        EnsA union = e1.union(e2);
        System.out.println("Union e1 ∪ e2 : " + union);

        // Test de intersection
        EnsA inter = e1.inter(e2);
        System.out.println("Intersection e1 ∩ e2 : " + inter);

        // Test de différence
        EnsA diff1 = e1.diff(e2);
        EnsA diff2 = e2.diff(e1);
        System.out.println("Différence e1 - e2 : " + diff1);
        System.out.println("Différence e2 - e1 : " + diff2);

        // Test d'inclusion
        System.out.println("e1 inclus dans e2 ? " + e1.inclus(e2));
        System.out.println("e2 inclus dans e1 ? " + e2.inclus(e1));

        // Test de cardinal et singleton
        System.out.println("Cardinal e1 : " + e1.cardinal());
        System.out.println("e1 est singleton ? " + e1.singleton());

        // Test d'appartenance
        System.out.println("2 appartient à e1 ? " + e1.appartient(2));
        System.out.println("5 appartient à e1 ? " + e1.appartient(5));

        // Test de copie
        EnsA copie = new EnsA(e1);
        System.out.println("Copie de e1 : " + copie);
        System.out.println("e1 égale à sa copie ? " + e1.equals(copie));

        // Test d'ensemble vide
        EnsA vide = new EnsA();
        System.out.println("Ensemble vide : " + vide);
        System.out.println("vide est vide ? " + vide.isEmpty());
    }
}
