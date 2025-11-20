import java.util.Scanner;

public class Somme {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier a : ");
        int a = sc.nextInt();
        System.out.print("Entrez un entier b : ");
        int b = sc.nextInt();
        int somme = a + b;
        System.out.println("La somme de a et b est : " + somme);
        sc.close();
    }
}
