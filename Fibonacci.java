import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nombre de termes k : ");
        int k = sc.nextInt();

        if (k <= 0) {
            System.out.println("Le nombre de termes doit être positif !");
        } else {
            System.out.println("Les " + k + " premiers termes de la suite de Fibonacci :");

            long a = 0, b = 1;
            for (int i = 1; i <= k; i++) {
                System.out.print(a + " ");
                long temp = a + b;
                a = b;
                b = temp;
            }
            System.out.println();
        }

        sc.close();
    }
}

