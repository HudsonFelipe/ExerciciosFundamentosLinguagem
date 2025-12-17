import java.util.Scanner;

public class Exercicio03 {
    
    public static void main(String[] args) throws Exception {
        System.out.println("Exercício 03 - Calcular a área de um retângulo.");
        var scanner = new Scanner(System.in);

        System.out.println("Informe a base do retângulo:");
        var base = scanner.nextDouble();
        System.out.println("Informe a altura do retângulo:");
        var altura = scanner.nextDouble();
        var area = base * altura;
        System.out.println("A área do retângulo é: " + area);

    }
}
