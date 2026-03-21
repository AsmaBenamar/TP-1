package partie3;
import java.util.Scanner;
public class Exercice9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int[][] M = new int[3][3];
        int somme = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Entrez l'element [" + i + "][" + j + "] : ");
                M[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                somme = somme + M[i][j];
            }
        }
        System.out.println("La somme des elements est : " + somme);

        sc.close();
	}

}
