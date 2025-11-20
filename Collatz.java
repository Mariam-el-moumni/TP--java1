import java.util.Scanner;

public class Collatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier n : ");
        int n = sc.nextInt();

        int steps = 0;
        int original = n;

        while (n != 1) {
            if (n % 2 == 0) {
                n /= 2;
            } else {
                n = 3 * n + 1;
            }
            steps++;
        }

        System.out.println("Nombre d'étapes pour atteindre 1 depuis " + original + " : " + steps);
        sc.close();
    }
}
