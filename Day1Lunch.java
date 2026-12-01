import java.util.Scanner;

public class AsteriskCounter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

    
        
        for (int counter = 0; counter < 5; counter++) {

            System.out.print("Enter number: ");
            numbers[counter] = input.nextInt();

        }

      
        for (int counter = 0; counter < 5; counter++) {

            for (int count = 1; count <= numbers[counter]; count++) {

                System.out.print("*");

            }

            System.out.println();
            }
        
  
    }
}
