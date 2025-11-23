public class Act4 {

    public static void main(String[] args) {

        

        String emailPattern = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        

        String phoneDigitsPattern = "^\\d{10}$";

        

        String phoneFlexiblePattern = "^\\(?\\d{3}\\)?[ -]?\\d{3}[ -]?\\d{4}$";



        

        String[] emails = {

            "adrianecuanico39@gmail.com",

            "adriane.cuanico@company.co",

            "bad-email@com",

            "no-at-symbol.com"

        };



        String[] phones = {

            "09171234567".substring(1),

            "9123456789",

            "(123) 456-7890",

            "123-45-6789",

            "12345678901"

        };



        System.out.println("Email validation results (pattern: " + emailPattern + ")\n");

        

        for (String e : emails) {

            boolean matches = e.matches(emailPattern);

            

            System.out.printf("%-25s : %s%n", e, matches ? "VALID" : "INVALID");

        }



        System.out.println("\nPhone validation results (digits-only pattern: " + phoneDigitsPattern + ")\n");

        

        for (String p : phones) {

            boolean matchesDigits = p.matches(phoneDigitsPattern);

            

            System.out.printf("%-20s : %s%n", p, matchesDigits ? "VALID" : "INVALID");

        }



        System.out.println("\nPhone validation results (flexible pattern: " + phoneFlexiblePattern + ")\n");

        

        for (String p : phones) {

            boolean matchesFlexible = p.matches(phoneFlexiblePattern);

            

            System.out.printf("%-20s : %s%n", p, matchesFlexible ? "VALID" : "INVALID");

        }

    }

}