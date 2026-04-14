import java.util.Scanner;

public class MiniCalculadora {
    public static void main(String[] args) {
     
        Scanner input = new Scanner(System.in);
        int operacao = -1;
        while (operacao != 0) {
        System.out.println("CALCULADORA SIMPLES");
        System.out.println("1 = ADIÇÃO");
        System.out.println("2 = SUBTRAÇÃO");
        System.out.println("3 = MULTIPLICAÇÃO");
        System.out.println("4 = DIVISÃO");
        System.out.println("0 = SAIR");
        System.out.println("Digite o numero da operação desejada: ");
            operacao = input.nextInt();
            if (operacao == 0) {
                break;
            } else {
                switch (operacao) {
                    case 1:
                        System.out.println("Digite o primeiro número: ");
                        double num1 = input.nextDouble();
                        System.out.println("Digite seu segundo número: ");
                        double num2 = input.nextDouble();
                        double soma = num1 + num2;
                        System.out.println("O resultado é: " + soma);
                        break;
                    case 2:
                        System.out.println("Digite o primeiro número: ");
                        double num3 = input.nextDouble();
                        System.out.println("Digite seu segundo número: ");
                        double num4 = input.nextDouble();
                        double subtracao = num3 - num4;
                        System.out.println("O resultado é: " + subtracao);
                        break;
                    case 3:
                        System.out.println("Digite o primeiro número: ");
                        double num5 = input.nextDouble();
                        System.out.println("Digite seu segundo número: ");
                        double num6 = input.nextDouble();
                        double multiplicacao = num5 * num6;
                        System.out.println("O resultado é: " + multiplicacao);
                        break;
                    case 4:
                        System.out.println("Digite o primeiro número: ");
                        double num7 = input.nextDouble();
                        System.out.println("Digite seu segundo número: ");
                        double num8 = input.nextDouble();
                        if (num8 == 0) {
                            System.out.println("Não é possivel fazer divisao por 0");
                        } else {
                            double divisao = num7 / num8;
                            System.out.println("O resultado é: " + divisao);
                        }
                        break;
                    default:
                        System.out.println("Operação inválida!");
                        break;

                }
                
            }
        }
        input.close();
    }
}