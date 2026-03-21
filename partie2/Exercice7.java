package partie2;
import java.util.Scanner;
public class Exercice7 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] T = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Entrez l'element " + i + " : ");
            T[i] = sc.nextInt();
        }
        System.out.print("Entrez le nombre a rechercher : ");
        int x = sc.nextInt();
        boolean trouve = false;
        for (int i = 0; i < 10; i++) {
            if (T[i] == x) {
                System.out.println("Nombre trouve a la position : " + i);
                trouve = true;
                break;
            }
        }
        if (!trouve) {
            System.out.println("Nombre non trouve dans le tableau");
        }
        sc.close();
	}
}
