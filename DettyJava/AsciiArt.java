

import java.util.Scanner;

public class ASCIIArt {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter drawing character: ");
        char drawingCharacter = input.next().charAt(0);

        
        char[][] house = new char[8][18];

        
        for (int row = 0; row < house.length; row++) {

            for (int column = 0; column < house[row].length; column++) {

                house[row][column] = ' ';

            }
        }

        
        for (int column = 0; column < 18; column++) {

            house[0][column] = '+';
            house[7][column] = '+';

        }

      
        for (int row = 1; row < 7; row++) {

            house[row][0] = '|';
            house[row][17] = '|';

        }

        
        house[1][8] = '/';
        house[1][9] = '\\';

        house[2][7] = '/';
        house[2][10] = '\\';

        house[3][6] = '/';
        house[3][11] = '\\';

        house[4][5] = '/';
        house[4][6] = '_';
        house[4][7] = '_';
        house[4][8] = '_';
        house[4][9] = '_';
        house[4][10] = '\\';

        
        house[5][5] = '|';
        house[5][10] = '|';

        house[6][5] = '|';
        house[6][10] = '|';

     
        house[5][7] = '[';
        house[5][8] = ']';

        
        house[6][5] = '|';
        house[6][6] = '_';
        house[6][7] = '_';
        house[6][8] = '_';
        house[6][9] = '_';
        house[6][10] = '|';

        
        for (int row = 0; row < house.length; row++) {

            for (int column = 0; column < house[row].length; column++) {

                System.out.print(house[row][column]);

            }

            System.out.println();

        }

        
    }
}
