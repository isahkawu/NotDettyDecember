public class Median{


public static double MedianSort (int[] numbers){



for (int count = 0; count < numbers.length; count++){

	for (int index =0; index < numbers.length - 1; index++){
	
	if (numbers[index] > numbers[index + 1]) {
	
	numbers[index] = numbers[index] + numbers[index + 1];
	numbers[index + 1] = numbers[index] - numbers[index + 1];
	numbers[index] = numbers[index] - numbers[index + 1];
	
	}
	
	
}

}
int middle = numbers.length / 2;

double median;

if (numbers.length % 2 == 1){

 median = numbers[middle];

}
else {

median = (numbers[middle - 1] + numbers[middle]) / 2;

}

return median;


}









public static void main(String[] args) {

int [] numbers = {5, 2, 6, 3, 4, 1};

System.out.println(MedianSort (numbers));

}


}
