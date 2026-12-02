
let numbers = [];


for (let counter = 0; counter < 5; counter++) {

    let number = Number(prompt("Enter number: "));
    numbers[counter] = number;

}


for (let counter = 0; counter < 5; counter++) {

    let asterix = "";

    for (let count = 1; count <= numbers[counter]; count++) {

         asterix+= "*";

    }

    console.log(asterix);

}
