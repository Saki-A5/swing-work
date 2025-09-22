import java.util.Random;
import java.util.Scanner;

public class Monday {

    public static void main(String[] args) {
        Random random = new Random();

        float number;

//        number = random.nextInt();
//        number = random.nextInt(1, 7);
//        System.out.println(number);

        Scanner scanner = new Scanner(System.in);
        System.out.print("input a number: ");
        number = scanner.nextFloat();

        if (number % 2 == 0) {
            System.out.println("it is an even number");
        } else {
            System.out.println("it is an odd number");
        }

        if (number > 0) {
            System.out.println("it is a positive number");
        } else if (number == 0) {
            System.out.println("it is zero");
        } else {
            System.out.println("it is a negative number");
        }


        System.out.print("\nenter another number: ");
        float num = scanner.nextFloat();
        System.out.print("Enter a number below to pick an arithmetic operation to perform: ");
        System.out.println("1. addition");
        System.out.println("2. subtraction");
        System.out.println("3. multiplication");
        System.out.println("4. division");
        int arithmetic = scanner.nextInt();

        if (arithmetic == 1) {
            System.out.println(number + num);
        } else if (arithmetic == 2) {
            System.out.println(number - num);
        } else if (arithmetic == 3) {
            System.out.println(number * num);
        } else if (arithmetic == 4) {
            System.out.println(number / num);
        } else {
            System.out.println("invalid operation");
        }


        System.out.println("\nselect a number representing the day of the week: ");
        System.out.println("1");
        System.out.println("2");
        System.out.println("3.");
        System.out.println("4.");
        System.out.println("5.");
        System.out.println("6.");
        System.out.println("7.");

        System.out.print("\ninput your choice: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("1 = Monday");
                break;
            case 2:
                System.out.println("2 = Tuesday");
                break;
            case 3:
                System.out.println("3 = Wednesday");
                break;
            case 4:
                System.out.println("4 = Thursday");
                break;
            case 5:
                System.out.println("5 = Friday");
                break;
            case 6:
                System.out.println("6 = Saturday");
                break;
            case 7:
                System.out.println("7 = Sunday");
                break;
            default:
                System.out.println("invalid choice");
        }

        System.out.println("select a number representing the month of the year: ");
        int month = scanner.nextInt();
        System.out.println("1. \n 2. \n 3. \n 4. \n 5. \n 6.\n 7. \n 8.\n 9. \n 10. \n 11. \n 12. \n");

        switch (month) {
            case 1:
                System.out.println("1 = January");
                break;
            case 2:
                System.out.println("2 = February");
                break;
            case 3:
                System.out.println("3 = March");
                break;
            case 4:
                System.out.println("4 = April");
                break;
            case 5:
                System.out.println("5 = May");
                break;
            case 6:
                System.out.println("6 = June");
                break;
            case 7:
                System.out.println("7 = July");
                break;
            case 8:
                System.out.println("8 = August");
                break;
            case 9:
                System.out.println("9 = September");
                break;
            case 10:
                System.out.println("10 = October");
                break;
            case 11:
                System.out.println("11 = November");
                break;
            case 12:
                System.out.println("12 = December");
                break;
            default:
                System.out.println("invalid choice");
        }
    }
}
