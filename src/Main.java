import java.util.*;

public class Main {

    public static double normalizarNota(double x) {
        if (x < 0 || x > 10) {
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10.");
        }
        return x * 10;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            try {
                System.out.print("Digite uma nota de 0 a 10 (-1 para sair): ");
                double x = sc.nextDouble();

                if (x == -1) {
                    break; // uso para sair do loop
                }

                double resultado = normalizarNota(x);
                System.out.println("Nota normalizada: " + resultado);

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                sc.next(); // limpar entrada inválida
            }

            System.out.println();
        }

        sc.close();
        System.out.println("Programa encerrado.");
    }
}