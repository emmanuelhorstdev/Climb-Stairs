import java.util.Scanner;

public class ClimbStairs {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número total de escadas para subir:");
        int n = scanner.nextInt();
        int resultado = contarManeiras(n);

        System.out.println("Para " + n + " degraus, existem " + resultado + " maneiras de subir.");
    }

    public static int contarManeiras(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }

        if (n <= 0) {
            return 0;
        }

        return contarManeiras(n - 1) + contarManeiras(n - 2);
    }
}
