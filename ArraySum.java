public class ArraySum {

    public static void main(String[] args) {
        
        int[] arr = new int[15];
        int value = 10;
        
        System.out.print("");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = value;
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
            value += 10;
        }
        System.out.println("\n");
        

        
        
        int sum = 0;
        for (int element : arr) {
            sum += element;
        }
        
        
        System.out.println("Sum : " + sum);
        

        double average = (double) sum / arr.length;
        
        System.out.println("Number of Elements: " + arr.length);
        System.out.println("Average: " + average);


        int averageInt = (int) average; 


        String parity = (averageInt % 2 == 0) ? "Even" : "Odd";
        

        System.out.println("The Average (" + averageInt + ") is: " + parity);
    }
}