import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int n = sc.nextInt();
        int[] vetor = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor " + i + ": ");
            vetor[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (vetor[i] % 2 == 0) {
                vetor[i] *= 2;
            } else {
                vetor[i] = (int)Math.pow(vetor[i], 2);
            }
        }

        System.out.print("Vetor resultante: [");
        for (int i = 0; i < n; i++) {
            System.out.print(vetor[i]);
            if (i < n - 1) System.out.print(", ");
        }
        System.out.println("]");
        sc.close();
    }
}
