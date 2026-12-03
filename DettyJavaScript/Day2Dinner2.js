function countNegative(numbers) {

    let counter = 0;

    for (let count = 0; count < numbers.length; count++) {

        if (numbers[count] < 0) {

            counter++;

        }

    }

    return counter;

}



let numbers = [10, -5, 20, -8, 15, -3];

console.log("Number of Negative Numbers: " + countNegative(numbers));
