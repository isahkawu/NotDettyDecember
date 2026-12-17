public class Task {

public static int secondSmallest(int [] numbers) {



int max = 0;
int min = 0;



if (numbers[0] > numbers[1]) {

max = numbers[0];
min = numbers[1];

}

else {

max = numbers[1];
min = numbers[0];

}

for (int index = 2; index < numbers.length; index++){

if (numbers[index] > max){
max = numbers[index];
max = min;

}

else if (numbers[index] > min){

min = numbers[index];

}
}
return min;
}



public static void main (String[] args){

int [] numbers = {5, 2, 10, 1, 3, 6, 4, 9, 6, 7, 8};
int result = secondSmallest(numbers);
System.out.println("Second Smallest Number: " + result);

}
}



