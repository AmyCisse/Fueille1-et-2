import java.util.*;

public class EnsA {

    private ArrayList<Integer> liste;

    public EnsA() {
        liste = new ArrayList<>();
    }

    public EnsA(int a) {
        this();
        liste.add(a);
    }

    public EnsA(EnsA e) {
        this();
        liste.addAll(e.liste);
    }

    public boolean isEmpty() {
        return liste.isEmpty();
    }

    public int cardinal() {
        return liste.size();
    }

    public boolean singleton() {
        return liste.size() == 1;
    }

    public String toString() {
        return liste.toString();
    }

    public boolean appartient(int a) {
        return liste.contains(a);
    }

    public void add(int a) {
        if (!appartient(a)) liste.add(a);
    }

    private void remove(int a) {
        liste.remove((Integer)a);
    }

    private int getE(int i) {
        return liste.get(i);
    }

    public EnsA union(EnsA e) {
        EnsA r = new EnsA(this);
        for (int x : e.liste) r.add(x);
        return r;
    }

    public EnsA inter(EnsA e) {
        EnsA r = new EnsA();
        for (int x : liste)
            if (e.appartient(x)) r.add(x);
        return r;
    }

    public EnsA diff(EnsA e) {
        EnsA r = new EnsA();
        for (int x : liste)
            if (!e.appartient(x)) r.add(x);
        return r;
    }

    public boolean inclus(EnsA e) {
        for (int x : liste)
            if (!e.appartient(x))
                return false;
        return true;
    }

    public boolean equals(Object o) {
        if (!(o instanceof EnsA)) return false;
        EnsA e = (EnsA)o;
        return liste.containsAll(e.liste)
                && e.liste.containsAll(liste);
    }
}

