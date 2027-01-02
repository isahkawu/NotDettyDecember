import java.util.Scanner;

public class CinemaSeats {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

     
        char[][] seats = new char[4][5];


       
        for (int row = 0; row < seats.length; row++) {

            for (int column = 0; column < seats[row].length; column++) {

                seats[row][column] = 'O';
                
            }
            System.out.println();

        }


        while (true) {

           
 
            System.out.print("\nEnter 1 to Choose a Seat or O to exit: ");

            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("O")) {

                break;

            }
           
           
          
            System.out.print("\nEnter row number (1-4): ");
            int row = input.nextInt();


            System.out.print("Enter seat number (1-5): ");
            int column = input.nextInt();


            
            if (row < 1 || row > 4 || column < 1 || column > 5) {

                System.out.println("Invalid row or seat number!");

            }

           
            else if (seats[row - 1][column - 1] == 'O') {

                seats[row - 1][column - 1] = 'X';

                System.out.println("Seat successfully reserved!");

            }

            
            else {

                System.out.println("Sorry! This seat is already taken.");

            }


           

        


      

        for ( row = 0; row < seats.length; row++) {

            for ( column = 0; column < seats[row].length; column++) {

                System.out.print(seats[row][column] + " ");

            }

            System.out.println();

        }

        }

    }
}
