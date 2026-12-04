function secondLargest(numbers) {

    let largest = numbers[0];

 
    for (let count = 0; count < numbers.length; count++) {

        if (numbers[count] > largest) {

            largest = numbers[count];

        }

    }

    let secondLargest = numbers[0];

    
    for (let count = 0; count < numbers.length; count++) {

        if (numbers[count] < largest && numbers[count] > secondLargest) {

            secondLargest = numbers[count];

        }

    }

    return secondLargest;

}



let numbers = [10, 5, 20, 8, 15, 3];

console.log("Second Largest Number: " + secondLargest(numbers));
