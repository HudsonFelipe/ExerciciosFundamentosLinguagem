import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        var scanner = new Scanner(System.in);
        System.out.println("Escolha um dos Exercícios:");
        System.out.println("1 - Comprimentar informando sua Idade com base no seu ano de nascimento.");
        System.out.println("2 - Calcular a área de um quadrado.");
        System.out.println("3 - Calcular a área de um retângulo.");
        System.out.println("4 - Recebe o nome e idade de 2 pessoas e imprime a diferença de idade entre elas.");
        System.out.println("Informe o numero do exercício que deseja executar:");
        var exercicio = scanner.nextInt();

        switch (exercicio) {
            case 1:
                Exercicio01.main(args);
                break;
            case 2:
                Exercicio02.main(args);
                break;
            case 3:
                Exercicio03.main(args);
                break;
            case 4:
                Exercicio04.main(args);
                break;
            default:
                System.out.println("Exercício inválido.");
                break;
        }
        
    }
}
