import java.util.Scanner;

public class Act3 {

    public static void main(String[] args) {

        

        Scanner scanner = new Scanner(System.in);



        System.out.print("Enter your name: ");

        String name = scanner.nextLine();



        System.out.print("Enter your age: ");

        int age = 0;

        

        if (scanner.hasNextInt()) {

            age = scanner.nextInt();

            scanner.nextLine(); 

        } 

        else {

            

            String ageStr = scanner.nextLine();

            try {

                age = Integer.parseInt(ageStr.trim());

            } 

            catch (NumberFormatException e) {

                age = 0;

            }

        }



        System.out.print("Enter your address: ");

        String address = scanner.nextLine();



        String output = String.format("My name is \"%s\", I am \"%d\" years old. I lived in \"%s\".", name, age, address);

        

        System.out.println(output);



        scanner.close();

    }

}