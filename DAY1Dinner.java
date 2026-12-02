public class DAY1Dinner {

public static int calculateWage(int successfulDeliveries) {

    int basePay = 5000;
    int amountPerParcel;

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

    int totalWage = (successfulDeliveries) * (amountPerParcel) + basePay;

    return totalWage;
}

public static void main(String[] args) {

    for (int rider = 1; rider <= 500; rider++) {

 int wage = calculateWage(25);

        System.out.println("Rider " + rider + " Daily Wage: ₦" + wage);
    }
}

}

