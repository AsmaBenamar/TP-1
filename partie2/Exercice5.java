package partie2;

import java.util.Scanner;

public class Exercice5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrer la taille du tableau :");
		int n = sc.nextInt();
		int[] T = new int[n];
		for(int i = 0; i < n ; i++) {
			System.out.println("Entrer l'element " + i + " = ");
			T[i] = sc.nextInt();
		}
        System.out.println("Les elements du tableau sont:");
        for(int i = 0; i < n ; i++) {
        	System.out.println(T[i]);
        }
        sc.close();
	}

}
