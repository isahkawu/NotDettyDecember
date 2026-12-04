import java.util.Arrays;

public class Day03Dinner3 {

  public static int [] ReverseArray (int [] numbers) {
  
  int [] reversed = new int [numbers.length];
  
  for (int index = numbers.length - 1; index >= 0; index--){
  
    reversed[numbers.length - 1 - index] = numbers[index];
  }
  return reversed;
  
  }

public static void main (String[] args){

int [] numbers = {5, 4, 3, 2, 1};

System.out.print(Arrays.toString(ReverseArray(numbers)));

}

}
