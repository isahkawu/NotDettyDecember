def calculateWage(successfulDeliveries):

    basePay = 5000

    if successfulDeliveries < 50:
        amountPerParcel = 160

    elif successfulDeliveries < 60:
        amountPerParcel = 200

    elif successfulDeliveries < 70:
        amountPerParcel = 250

    else:
        amountPerParcel = 500

    totalWage = (successfulDeliveries * amountPerParcel) + basePay

    return totalWage



for rider in range(1, 501):

    wage = calculateWage(40)

    print("Rider", rider, "Daily Wage: ₦", wage)
