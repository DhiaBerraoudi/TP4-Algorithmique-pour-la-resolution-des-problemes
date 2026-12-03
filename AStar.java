import java.io.File;
import java.util.*;


class Noeud implements Comparable<Noeud> {
    int ville;           
    boolean[] visite;   
    double g, f;        
    Noeud parent;        

    Noeud(int ville, boolean[] visite, double g, double h, Noeud parent) {
        this.ville = ville; this.visite = visite;
        this.g = g; this.f = g + h; this.parent = parent;
    }
    public int compareTo(Noeud o) { return Double.compare(f, o.f); }
}

public class AStar {
    static int n;
    static double[] x, y;

    static double dist(int a, int b) {
        return Math.sqrt((x[a]-x[b])*(x[a]-x[b]) + (y[a]-y[b])*(y[a]-y[b]));
    }

    static double h(int courante, boolean[] visite) {
        List<Integer> villes = new ArrayList<>();
        villes.add(courante);
        for (int v = 0; v < n; v++) if (!visite[v]) villes.add(v);

        int k = villes.size();
        if (k <= 1) return 0;                       

        List<Edge> aretes = new ArrayList<>();
        for (int i = 0; i < k; i++)
            for (int j = i + 1; j < k; j++)
                aretes.add(new Edge(i, j, dist(villes.get(i), villes.get(j))));
        return Kruskal.run(k, aretes);
    }

    static boolean toutVisite(boolean[] visite) {
        for (boolean b : visite) if (!b) return false;
        return true;
    }

    public static void main(String[] args) throws Exception {
        n = 15;
        x = new double[n]; y = new double[n];
        try (Scanner sc = new Scanner(new File("us_capitals.txt"))) {
             for (int i = 0; i < n; i++) {
                 sc.nextInt();
                 x[i] = sc.nextDouble();
                 y[i] = sc.nextDouble();
             }
        } 

        PriorityQueue<Noeud> file = new PriorityQueue<>();

       
        for (int s = 0; s < n; s++) {
            boolean[] v = new boolean[n];
            v[s] = true;
            file.add(new Noeud(s, v, 0, h(s, v), null));
        }

        Noeud sol = null;
        while (!file.isEmpty()) {
            Noeud cur = file.poll();                     
            if (toutVisite(cur.visite)) { sol = cur; break; }   

            for (int v = 0; v < n; v++) {
                if (!cur.visite[v]) {                    
                    boolean[] v2 = cur.visite.clone();
                    v2[v] = true;
                    double g2 = cur.g + dist(cur.ville, v);
                    file.add(new Noeud(v, v2, g2, h(v, v2), cur));
                }
            }
        }

        
        LinkedList<Integer> chemin = new LinkedList<>();
        for (Noeud c = sol; c != null; c = c.parent) chemin.addFirst(c.ville + 1);
        System.out.println("Chemin : " + chemin);
        System.out.println("Cout   : " + sol.g);
    }
}