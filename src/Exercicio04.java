import java.util.Scanner;

public class Exercicio04 {
    
    public static void main(String[] args) throws Exception {
        System.out.println("Exercício 04 - Recebe o nome e idade de 2 pessoas e imprime a diferença de idade entre elas.");
        var scanner = new Scanner(System.in);

        System.out.println("Informe o nome da primeira pessoa:");
        var nome1 = scanner.next();
        System.out.println("Informe a idade da primeira pessoa:");
        var idade1 = scanner.nextInt();

        System.out.println("Informe o nome da segunda pessoa:");
        var nome2 = scanner.next();
        System.out.println("Informe a idade da segunda pessoa:");
        var idade2 = scanner.nextInt();

        var diferencaIdade = Math.abs(idade1 - idade2);
        System.out.println("A diferença de idade entre " + nome1 + " e " + nome2 + " é de " + diferencaIdade + " anos.");
    }
}
