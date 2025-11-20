import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la longueur a : ");
        int a = sc.nextInt();
        System.out.print("Entrez la longueur b : ");
        int b = sc.nextInt();
        System.out.print("Entrez la longueur c : ");
        int c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Triangle équilatéral");
            } else if (a == b || b == c || a == c) {
                System.out.println("Triangle isocèle");
            } else {
                System.out.println("Triangle scalène");
            }
        } else {
            System.out.println("Ce n'est pas un triangle valide.");
        }
        sc.close();
    }
}
