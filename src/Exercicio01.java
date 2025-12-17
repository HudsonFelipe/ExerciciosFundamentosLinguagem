import java.time.OffsetDateTime;
import java.util.Scanner;

public class Exercicio01 {
    
    public static void main(String[] args) throws Exception {
        var anoAtual = OffsetDateTime.now().getYear();

        System.out.println("Exercício 01 - Comprimentar informando sua Idade com base no seu ano de nascimento.");
        var scanner = new Scanner(System.in);
        System.out.println("Informe o seu ano de nascimento:");
        var anoNascimento = scanner.nextInt();
        System.out.println("Informe o seu nome:");
        var nome = scanner.next();

        var idade = anoAtual - anoNascimento;
        System.out.println("Olá " + nome + ", você tem " + idade + " anos.");
    }
}
