import java.util.Scanner;

public class Calculadora {
    private double lado;
    private double base;
    private double altura;
    private double raio;
    private int opcao;

    public void menu() {
        System.out.println("Calcular Área");
        System.out.println("1 - Calcular Área do Quadrado");
        System.out.println("2 - Calcular Área do Retângulo");
        System.out.println("3 - Calcular Área do Círculo");
        System.out.println("0 - Sair");
    }

    public void executar() { 

            Scanner digitar = new Scanner(System.in);
            
            System.out.print("Escolha uma opção: ");
            opcao = digitar.nextInt();
            
            switch (opcao) {
            case 1:
            System.out.print("Digite o lado do quadrado: ");
            lado = digitar.nextDouble();
            System.out.printf("Área do quadrado: %.2f%n",Math.pow(lado, 2));
            break;
            
            case 2:
            System.out.print("Digite a base do retângulo: ");
            base = digitar.nextDouble();
            System.out.print("Digite a altura do retângulo: ");
            altura = digitar.nextDouble();
            System.out.printf("Área do retângulo: %.2f%n", base * altura);
            break;
            
            case 3:
            System.out.print("Digite o raio do círculo: ");
            raio = digitar.nextDouble();
            System.out.printf("Área do círculo: %.2f%n", 3.14 * (raio * raio));
            break;
            
            case 0:
            System.out.println("Saindo do sistema...");
            break;
            
            default:
            System.out.println("Opção inválida!");

            }

        }
    
}




    
    
