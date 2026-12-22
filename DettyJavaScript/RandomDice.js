

let frequent = new Array(13).fill(0);



for (let count = 1; count <= 36000000; count++) {

    let face1 = 1 + Math.floor(Math.random() * 6);

    let face2 = 1 + Math.floor(Math.random() * 6);

    let sum = face1 + face2;

    frequent[sum]++;

}



console.log("Face\tFrequency");

for (let count = 2; count <= 12; count++) {

    console.log(count + "\t" + frequent[count]);

}
