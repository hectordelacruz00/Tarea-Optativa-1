//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num1, num2;

        System.out.print("Ingresa el primer número entero: ");
        num1 = entrada.nextInt();
        System.out.print("Ingresa el segundo número entero: ");
        num2 = entrada.nextInt();

        int resultado = num1 * num2;

        System.out.println("El resultado de la multiplicación es: " + resultado);
    }
}