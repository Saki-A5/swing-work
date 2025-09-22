import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String name = "Solomon";
        System.out.println(name);
        int age;
        age = 28;
        System.out.println("my age is " + age);
        double num = 5.0;
        float num1 = 6.785f;
        long num2 = 67888999L;
        boolean bill = true;
        System.out.println(bill);
        System.out.println(num);
        System.out.println(num1);
        System.out.println(num2);

//        Scanner myObj = new Scanner(System.in); // creating a scanner object
//        System.out.println("Enter your username: ");
//        String name = myObj.nextLine(); // read user input
//        System.out.println(name);

        int x = 10;
        int y = 20;
        x += 7;
        int sum = y/x;
        int sub = y%x;
        System.out.println(x);

        if (x > y) {
            System.out.println(x);
        } else {
            System.out.println(y);
        }

        int a = 80;
        int b = 60;
        int c = 40;
        int f = 0;

        Scanner myObj = new Scanner(System.in);
        System.out.print("your name: ");
        String myName = myObj.nextLine();
        System.out.println("your grade: ");
        int grade = myObj.nextInt();
        myObj.close();
    }
}