import java.util.Scanner;

public class MaxTrois {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le premier nombre (a) : ");
        int a = sc.nextInt();
        System.out.print("Entrez le deuxième nombre (b) : ");
        int b = sc.nextInt();
        System.out.print("Entrez le troisième nombre (c) : ");
        int c = sc.nextInt();
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        System.out.println("Le maximum est : " + max);
        sc.close();
    }
}

