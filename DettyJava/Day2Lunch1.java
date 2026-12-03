import java.util.Scanner;

public class Day2Lunch {

public static void main( String[] args) {

Scanner input = new Scanner(System.in);


System.out.print("Enter A Number: ");

int number = input.nextInt();

for (int count = 2; count <= number; count++){

    int counter = 0;
    
    
    
  for (int index = 1; index <=count; index++){
  
    if (count % index == 0){
    
      counter++;
    
    
    }
  

  
  }
  if (counter == 2) {
  
  System.out.println(count);
  
  }

}

} 

}
