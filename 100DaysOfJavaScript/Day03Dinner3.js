
function reverseArray(numbers) {

    let reversed = [];

    for (let index = numbers.length - 1; index >= 0; index--) {

        reversed[numbers.length - 1 - index] = numbers[index];

    }

    return reversed;
}


let numbers = [5, 4, 3, 2, 1];

console.log(reverseArray(numbers));

