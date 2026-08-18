import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Seja bem-vindo(a) à calculadora em Java");
        int i = 0;
        int quantidade = 20;
        while (i < quantidade) {
        System.out.println("""
                            1-Somar
                            2-Subtrair
                            3-Multiplicar
                            4-Divisão
                            5-Raiz quadrada do número escolhido
                           """);
        int  sla = text.nextInt();
        if (sla == 1) {
            System.out.println("Me fale o primeiro numero");
            int number1 = text.nextInt();
            System.out.println("Me fale o outro número");
            int number2 = text.nextInt();
            int result1 = number1 + number2;
            System.out.println("O resultado é " + result1);
            i++;
        } else if (sla == 2) {
            System.out.println("Me fale o primeiro número");
            int number3 = text.nextInt();
            System.out.println("Me fale o segundo número");
            int number4 = text.nextInt();
            int result2 =  number3 - number4;
            System.out.println("O resultado é de " + result2);
            i++;
        } else if (sla == 3) {
            System.out.println("Me fale o primeiro número");
            int number5 = text.nextInt();
            System.out.println("Me fale o segundo número");
            int number6 = text.nextInt();
            int result3 = number5 * number6;
            System.out.println("O resultado é de " + result3);
            i++;
        } else if (sla == 4) {
            System.out.println("Me fale o primeiro número");
            int number7 = text.nextInt();
            System.out.println("Me fale o segundo número");
            int number8 = text.nextInt();
            int result4 = number7 / number8;
            System.out.println("O resultado é de " + result4);
            i++;
        } else if (sla == 5) {
            System.out.println("Me fale o número que desejar");
            int number = text.nextInt();
            double result = Math.sqrt(number);
            System.out.println("O resultado é de " + result);
            i++;
        } else {
            System.out.println("Resposta inválida!!");
        }
        }
    }
}