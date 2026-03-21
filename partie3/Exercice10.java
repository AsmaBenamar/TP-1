package partie3;
import java.util.Scanner;
public class Exercice10 {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        int[][] M = new int[3][3];
	        int[][] T = new int[3][3];
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print("Entrez l'element [" + i + "][" + j + "] : ");
	                M[i][j] = sc.nextInt();
	            }
	        }
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                T[j][i] = M[i][j];
	            }
	        }
	        System.out.println("Matrice originale :");
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(M[i][j] + " ");
	            }
	            System.out.println();
	        }
	        System.out.println("Matrice transposee :");
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(T[i][j] + " ");
	            }
	            System.out.println();
	        }
	        sc.close();
	}
}
