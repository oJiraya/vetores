import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um nome: ");
        String nome = sc.nextLine();
        char[] vetor = nome.toCharArray();
        for (int i = 0; i < vetor.length / 2; i++) {
            char temp = vetor[i];
            vetor[i] = vetor[vetor.length - 1 - i];
            vetor[vetor.length - 1 - i] = temp;
        }
        System.out.println("Nome invertido: " + new String(vetor));
        sc.close();
    }
}
