import java.util.Scanner;

public class TutorialOne {
    public static void main(String[] args) {
        System.out.println("Hello World");
        String mayar ="Hello World";
        System.out.println(mayar);
        String nauar ="My Name Is Mayar";
        System.out.println(mayar+ " " + nauar );




        System.out.println("12*3 = 36");

        int firstNum = 12;
        int secondNum = 3;

        int n1;
        int n2;
        int Hello, world;

        Hello = 12;

        int result = firstNum*secondNum;
        System.out.println(firstNum+" * "+secondNum+" = "+result);
        System.out.println(12*3);
        System.out.println("result: 3+4");
        System.out.println("result: " + 3+4);
        System.out.println("result: " + 3+"4");
        System.out.println("result: " + (3+4));

        Scanner scanner = new Scanner(System.in);
        System.out.println("input values for firstNum: ");
        firstNum = scanner.nextInt();
        System.out.println("input values for secondNum: ");
        secondNum = scanner.nextInt();
        System.out.println("New values are firstNum: " + firstNum + " , and secondNum: " + secondNum);

    }
}