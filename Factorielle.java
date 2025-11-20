import java.util.Scanner;

public class Factorielle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier n : ");
        int n = sc.nextInt();

        long fact = 1L;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }

        System.out.println(n + "! = " + fact);
        sc.close();
    }
}

