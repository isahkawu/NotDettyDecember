

let numberOfPeople = Number(prompt("Enter the number of people: "));

let slicesPerBox = 0;
let pricePerBox = 0;


    console.log("Number of people must be greater than zero.");


    console.log("\nPIZZA MENU");
    console.log("1. Sapa size ------> 4 slices ---- ₦2,500");
    console.log("2. Small Money ---> 6 slices ---- ₦2,900");
    console.log("3. Big boys -------> 8 slices ---- ₦4,000");
    console.log("4. Odogwu ---------> 12 slices --- ₦5,200");

    let pizzaChoice = Number(prompt("SELECT THE PIZZA CHOICE (1-4): "));

    switch (pizzaChoice) {
        case 1:
            slicesPerBox = 4;
            pricePerBox = 2500;
            break;

        case 2:
            slicesPerBox = 6;
            pricePerBox = 2900;
            break;

        case 3:
            slicesPerBox = 8;
            pricePerBox = 4000;
            break;

        case 4:
            slicesPerBox = 12;
            pricePerBox = 5200;
            break;

        default:
            console.log("Invalid pizza selection!");
    }

    if (slicesPerBox !== 0) {

    
        let boxesNeeded = Math.ceil(numberOfPeople / slicesPerBox);

      
        let totalSlices = boxesNeeded * slicesPerBox;
        let leftoverSlices = totalSlices - numberOfPeople;

      
        let totalPrice = boxesNeeded * pricePerBox;

        
        console.log("\n----- ORDER SUMMARY -----");
        console.log("Number of boxes of pizza to buy = " + boxesNeeded + " boxes");
        console.log("Number of leftover slices = " + leftoverSlices + " slices");
        console.log("Total price = ₦" + totalPrice);
    }

