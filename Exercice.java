import java.io.File;
import java.util.Scanner;

public class Exercice {
    static int n;              
    static double[] x, y;      
    static int[] chemin;     
    static boolean[] visite;   

    
    static double dist(int a, int b) {
        return Math.sqrt((x[a]-x[b])*(x[a]-x[b]) + (y[a]-y[b])*(y[a]-y[b]));
    }

    static boolean dfs(int taille) {
        if (taille == n) return true;         

        for (int v = 0; v < n; v++) {          
            if (!visite[v]) {                  
                visite[v] = true;              
                chemin[taille] = v;            
                if (dfs(taille + 1)) return true;  
                visite[v] = false;             
            }
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        n = 30;                         
        x = new double[n];
        y = new double[n];
        chemin = new int[n];
        visite = new boolean[n];

        Scanner sc = new Scanner(new File("us_capitals.txt"));
        for (int i = 0; i < n; i++) {
            sc.nextInt();                   
            x[i] = sc.nextDouble();
            y[i] = sc.nextDouble();
        }

        dfs(0);
        double cout = 0;
        for (int i = 0; i < n; i++) {
            System.out.print((chemin[i] + 1) + " ");
            if (i > 0) cout += dist(chemin[i-1], chemin[i]);
        }
        System.out.println();
        System.out.println("Cout = " + cout);
        sc.close();
    }
}