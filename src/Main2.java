import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
        System.out.print("your name: ");
        String myName = myObj.nextLine();

        System.out.print("your age: ");
        int age = myObj.nextInt();

        System.out.print("your salary: ");
        double salary = myObj.nextDouble();

        System.out.print("are you a staff? (true/false): ");
        boolean isStaff = myObj.nextBoolean();

        System.out.println(myName);
        System.out.println(age);
        System.out.println(salary);
        System.out.println(isStaff);

        myObj.close();
    }
}
