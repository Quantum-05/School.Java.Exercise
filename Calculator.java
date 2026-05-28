import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.println("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.println("Enter operation (+, -, *, /): ");
        char operation = input.next().charAt(0);

        double result;
        boolean validOperation = true;


        switch (operation) {
            case '+':
                result = num1 + num2;                                                                                                                                                                                                                                                                                                                                                                                                                                           
                System.out.println( + num1 +" + " + num2 +" = " +result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println(+ num1 +" - " + num2 +" = " +result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println(+ num1 +" * " + num2 +" = " + result);
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println(+ num1 +" / " + num2 +" = " + result);
                } else {
                    System.out.println("Can not divide by zero!");
                }
                break;
            default:
                System.out.println("Error: Invalid operation!");
                validOperation = false;
        }
    }
}