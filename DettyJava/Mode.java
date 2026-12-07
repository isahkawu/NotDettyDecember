public class Mode {


public static int ModeSort(int[] numbers){

        int mode = numbers[0];
        int highestCount = 0;

        for (int count = 0; count < numbers.length; count++) {

            int currentCount = 0;

            for (int index = 0; index < numbers.length; index++) {

                if (numbers[count] == numbers[index]) {
                    currentCount++;
                }
            }

            if (currentCount > highestCount) {
                highestCount = currentCount;
                mode = numbers[count];
                
                
            }
            
            
           
        }
        
       return mode;

}


    public static void main(String[] args) {


int[] numbers = {2, 3, 3, 4, 5, 3, 6, 2};

  System.out.println(ModeSort(numbers));
       
        
    }
    
  
}
