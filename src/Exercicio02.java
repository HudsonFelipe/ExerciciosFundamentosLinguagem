import java.util.Scanner;

public class Exercicio02 {
    
    public static void main(String[] args) throws Exception {
        System.out.println("Exercício 02 - Calcular a área de um quadrado.");
        var scanner = new Scanner(System.in);

        System.out.println("Informe o tamanho do lado do quadrado:");
        var lado = scanner.nextDouble();
        var area = lado * lado;
        System.out.println("A área do quadrado é: " + area);
    }
}
