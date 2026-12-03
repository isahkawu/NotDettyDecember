# Python Day2Lunch2

initialBalance = 1000

while True:

    print("\nATM SIMULATION MENU")
    print("Enter 1 -----> Deposit")
    print("Enter 2 -----> Withdraw")
    print("Enter 3 -----> Balance")
    print("Enter 4 -----> Exit")

    Userinput = int(input("\nChoose an Option: "))

    match Userinput:

        case 1:

            amountDeposited = int(input("Enter Amount to Deposit: "))

            initialBalance = initialBalance + amountDeposited

            print("Amount Added Successfully")


        case 2:

            amountWithdraw = int(input("Enter Amount you want to Withdraw: "))

            if initialBalance >= amountWithdraw:

                initialBalance = initialBalance - amountWithdraw

                print("Amount Withdrawn Successfully")

            else:

                print("Insufficient Balance")


        case 3:

            print("Your Balance is:", initialBalance)


        case 4:

            print("Thank you for using our ATM!")

            break


        case _:

            print("Enter a Valid Number")
