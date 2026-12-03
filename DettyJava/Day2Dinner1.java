public class Day2Dinner1 {

public static int secondLargest(int[] numbers) {

    int largest = numbers[0];

    
    for (int count = 0; count < numbers.length; count++) {

        if (numbers[count] > largest) {
public static int secondLargest(int[] numbers) {

    int largest = numbers[0];

    
            largest = numbers[count];

        }

    }

    int secondLargest = Integer.MIN_VALUE;

     secondLargest(int[] numbers) {

    int largest = numbers[0];

   
    for (int count = 0; count < numbers.length; count++) {

        if (numbers[count] < largest && numbers[count] > secondLargest) {

            secondLargest = numbers[count];

        }

    }

    return secondLargest;

}


public static void main(String[] args) {

    int[] numbers = {10, 5, 20, 8, 15, 3};

    System.out.println("Second Largest Number: " + secondLargest(numbers));

}


}

