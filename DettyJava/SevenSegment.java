import java.util.Scanner;

public class SevenSegment {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        

        while (true) {

            System.out.print("Enter an 8-bit binary value (or x to quit): ");
            String binary = input.nextLine();

            
            if (binary.equalsIgnoreCase("x")) {
                break;
            }

            
            if (binary.length() != 8) {
                System.out.println("Please enter exactly 8 bits!");
                continue;
            }
            
            int count;
            
        for ( count = 0; count < binary.length(); count++) {

          if (binary.charAt(count) != '0' && binary.charAt(count) != '1') {
                System.out.println("Invalid input! Use only 0 and 1.");
                    break;
                    }
            }
       if (count < binary.length()){
       
              continue;
       }
       
       
       


     char[][] display = new char[5][4];

            
            for (int row = 0; row < display.length; row++) {

                for (int column = 0; column < display[row].length; column++) {

                    display[row][column] = ' ';

                }
            }
           
       
switch (binary){


  case "01101111":
  
  

display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';

display[1][0] = '#';
display[1][1] = ' ';
display[1][2] = ' ';
display[1][3] = '#';

display[2][0] = '#';
display[2][1] = '#';
display[2][2] = '#';
display[2][3] = '#';

display[3][1] = ' ';
display[3][2] = ' ';
display[3][3] = '#';

display[4][0] = '#';
display[4][1] = '#';
display[4][2] = '#';
display[4][3] = '#';
      
      break;
      
      
      
     
      case "01111111":


display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';

display[1][0] = '#';
display[1][1] = ' ';
display[1][2] = ' ';
display[1][3] = '#';

display[2][0] = '#';
display[2][1] = '#';
display[2][2] = '#';
display[2][3] = '#';

display[3][0] = '#';
display[3][1] = ' ';
display[3][2] = ' ';
display[3][3] = '#';

display[4][0] = '#';
display[4][1] = '#';
display[4][2] = '#';
display[4][3] = '#';
      
      break;
    
  case "00111111":  
display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';
    
display[1][3] = '#';    
    
display[4][3] = '#';    
 break;   
    
 case "00000111":



display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';

display[1][0] = '#';
display[1][1] = ' ';
display[1][2] = ' ';


display[2][0] = '#';
display[2][1] = '#';
display[2][2] = '#';
display[2][3] = '#';

display[3][0] = '#';
display[3][1] = ' ';
display[3][2] = ' ';
display[3][3] = '#';

display[4][0] = '#';
display[4][1] = '#';
display[4][2] = '#';
display[4][3] = '#';
      
      break;
          
  case "01111101":


display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';

display[1][0] = '#';
display[1][1] = ' ';
display[1][2] = ' ';


display[2][0] = '#';
display[2][1] = '#';
display[2][2] = '#';
display[2][3] = '#';


display[3][1] = ' ';
display[3][2] = ' ';
display[3][3] = '#';

display[4][0] = '#';
display[4][1] = '#';
display[4][2] = '#';
display[4][3] = '#';
      
      break;
              
 case "01101101":


display[0][0] = '#';
display[0][3] = '#';

display[1][0] = '#';
display[1][1] = ' ';
display[1][2] = ' ';
display[1][3] = '#';

display[2][0] = '#';
display[2][1] = '#';
display[2][2] = '#';
display[2][3] = '#';


display[3][1] = ' ';
display[3][2] = ' ';
display[3][3] = '#';


display[4][3] = '#';

      break;
               
    case "01100110":

display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';


display[1][1] = ' ';
display[1][2] = ' ';
display[1][3] = '#';

display[2][0] = '#';
display[2][1] = '#';
display[2][2] = '#';
display[2][3] = '#';

display[3][1] = ' ';
display[3][2] = ' ';
display[3][3] = '#';

display[4][0] = '#';
display[4][1] = '#';
display[4][2] = '#';
display[4][3] = '#';
      
      break;     
      
   case "01001111":

display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';

display[1][1] = ' ';
display[1][2] = ' ';
display[1][3] = '#';

display[2][0] = '#';
display[2][1] = '#';
display[2][2] = '#';
display[2][3] = '#';

display[3][0] = '#';
display[3][1] = ' ';
display[3][2] = ' ';

display[4][0] = '#';
display[4][1] = '#';
display[4][2] = '#';
display[4][3] = '#';
      
      break;     
     
        case "01011011":
display[0][3] = '#';

display[1][1] = ' ';
display[1][2] = ' ';
display[1][3] = '#';


display[2][3] = '#';


display[3][3] = '#';


display[4][3] = '#';
      
      break;
     
      case "00000110":

display[0][0] = '#';
display[0][1] = '#';
display[0][2] = '#';
display[0][3] = '#';

display[1][0] = '#';
display[1][1] = ' ';
display[1][2] = ' ';
display[1][3] = '#';

display[3][0] = '#';
display[3][1] = ' ';
display[3][2] = ' ';
display[3][3] = '#';

display[4][0] = '#';
display[4][1] = '#';
display[4][2] = '#';
display[4][3] = '#';
      
      break;   
      
}


 for (int row = 0; row < display.length; row++) {

                for (int column = 0; column < display[row].length; column++) {

                    System.out.print(display[row][column]);

                }
                System.out.println();
           
            }


 }
  }
}































