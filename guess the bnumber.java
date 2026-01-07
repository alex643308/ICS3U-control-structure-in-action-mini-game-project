import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       System.out.println("inpujt the first number (less than 5):");
       int num1 = scanner.nextInt();
           for (int i = 1; i <= 5; i++) {
           if (num1 == 4) {
               System.out.println("u guessed the correct number!");
               break;
           } else  if (num1 > 5) {
                   System.out.println("Invaild input, Try again");
                   break;
           } else {
                   System.out.println("Incorrect");
                   break;
           }
           }
    }
}