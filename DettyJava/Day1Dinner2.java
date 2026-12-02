import java.util.Scanner;

public class Day1Dinner2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numberOfPeople;
        int slicesPerBox = 0;
        int pricePerBox = 0;

        System.out.print("Enter the number of people: ");
        numberOfPeople = input.nextInt();
        
      

        System.out.println("\nPIZZA MENU");
        System.out.println("1. Sapa size -----> 4 slices ---- ₦2,500");
        System.out.println("2. Small Money ----> 6 slices --- ₦2,900");
        System.out.println("3. Big boys -------> 8 slices --- ₦4,000");
        System.out.println("4. Odogwu ---------> 12 slices -- ₦5,200");

        System.out.print("\nSELECT THE PIZZA CHOICE (1-4): ");
        int pizzaChoice = input.nextInt();

        switch (pizzaChoice) {
            case 1:
                slicesPerBox = 4;
                pricePerBox = 2500;
                break;

            case 2:
                slicesPerBox = 6;
                pricePerBox = 2900;
                break;

            case 3:
                slicesPerBox = 8;
                pricePerBox = 4000;
                break;

            case 4:
                slicesPerBox = 12;
                pricePerBox = 5200;
                break;

            default:
                System.out.println("Invalid pizza selection!");
        
                return;
        }

        if (numberOfPeople <= 0) {
            System.out.println("Number of people must be greater than zero.");
            
            return;
        }

        
        int boxesNeeded = (int) Math.ceil((double) numberOfPeople / slicesPerBox);


        int totalSlices = boxesNeeded * slicesPerBox;
        int leftoverSlices = totalSlices - numberOfPeople;


        int totalPrice = boxesNeeded * pricePerBox;

        
System.out.println("\n----- ORDER SUMMARY -----");
System.out.println("Number of boxes of pizza to buy = " + boxesNeeded + " boxes");
System.out.println("Number of leftover slices = " + leftoverSlices + " slices");
        System.out.println("Total price = ₦" + totalPrice);


    }
}
