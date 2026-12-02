

numberOfPeople = int(input("Enter the number of people: "))

slicesPerBox = 0
pricePerBox = 0

if numberOfPeople <= 0:
    print("Number of people must be greater than zero.")

else:

    print("\nPIZZA MENU")
    print("1. Sapa size ------> 4 slices ---- ₦2,500")
    print("2. Small Money ---> 6 slices ---- ₦2,900")
    print("3. Big boys -------> 8 slices ---- ₦4,000")
    print("4. Odogwu ---------> 12 slices --- ₦5,200")

    pizzaChoice = int(input("\nSELECT THE PIZZA CHOICE (1-4): "))

    match pizzaChoice:
        case 1:
            slicesPerBox = 4
            pricePerBox = 2500

        case 2:
            slicesPerBox = 6
            pricePerBox = 2900

        case 3:
            slicesPerBox = 8
            pricePerBox = 4000

        case 4:
            slicesPerBox = 12
            pricePerBox = 5200

        case _:
            print("Invalid pizza selection!")

    if slicesPerBox != 0:

    
        boxesNeeded = -(-numberOfPeople // slicesPerBox)

        
        totalSlices = boxesNeeded * slicesPerBox
        leftoverSlices = totalSlices - numberOfPeopl
        
        totalPrice = boxesNeeded * pricePerBox

    
        print("\n----- ORDER SUMMARY -----")
        print("Number of boxes of pizza to buy =", boxesNeeded, "boxes")
        print("Number of leftover slices =", leftoverSlices, "slices")
        print("Total price = ₦", totalPrice)
