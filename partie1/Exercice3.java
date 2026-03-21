package partie1;
import java.util.Scanner;
public class Exercice3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrer un nombre :");
		int a = sc.nextInt();
		System.out.println("Tableau de multiplication :");
		for(int i = 0; i<=10 ; i++) {
			System.out.println(a + "x" + i + "=" + (a*i));
		}
        sc.close();
	}

}
