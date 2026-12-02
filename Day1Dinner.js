function calculateWage(successfulDeliveries) {

    let basePay = 5000;
    let amountPerParcel;

    if (successfulDeliveries < 50) {
        amountPerParcel = 160;
    }
    else if (successfulDeliveries < 60) {
        amountPerParcel = 200;
    }
    else if (successfulDeliveries < 70) {
        amountPerParcel = 250;
    }
    else {
        amountPerParcel = 500;
    }

    let totalWage = (successfulDeliveries * amountPerParcel) + basePay;

    return totalWage;
}



for (let rider = 1; rider <= 500; rider++) {

    let wage = calculateWage(40);

    console.log("Rider " + rider + " Daily Wage: ₦" + wage);
}
