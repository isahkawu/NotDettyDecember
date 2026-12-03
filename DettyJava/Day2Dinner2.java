public class Day2Dinner2 {

    public static int countNegative(int[] numbers) {

        int counter = 0;

        for (int count = 0; count < numbers.length; count++) {

            if (numbers[count] < 0) {

                counter++;

            }

        }

        return counter;

    }


    public static void main(String[] args) {

        int[] numbers = {10, -5, 20, -8, 15, -3};

        System.out.println("Number of Negative Numbers: " + countNegative(numbers));

    }

}
