import java.util.Scanner;
import java.util.Arrays;

public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int n = sc.nextInt();
        int[] vetor = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor " + i + ": ");
            vetor[i] = sc.nextInt();
        }

        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-1-i; j++) {
                if (vetor[j] > vetor[j+1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = temp;
                }
            }
        }

        System.out.println("Vetor ordenado: " + Arrays.toString(vetor));
        System.out.print("Digite um nome: ");
        sc.nextLine();
        String nome = sc.nextLine();
        int vogais = 0;
        for (int i = 0; i < nome.length(); i++) {
            char c = Character.toLowerCase(nome.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vogais++;
            }
        }
        System.out.println("Quantidade de vogais: " + vogais);
        sc.close();
    }
}
