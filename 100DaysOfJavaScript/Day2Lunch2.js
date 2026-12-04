// JavaScript Day2Lunch2
 
 
 let initialBalance = 1000;

while (true) {

    console.log("\nATM SIMULATION MENU");
    console.log("Enter 1 -----> Deposit");
    console.log("Enter 2 -----> Withdraw");
    console.log("Enter 3 -----> Balance");
    console.log("Enter 4 -----> Exit");

    let Userinput = parseInt(prompt("Choose an Option: "));

    switch (Userinput) {

        case 1:

            let amountDeposited = parseInt(prompt("Enter Amount to Deposit: "));

            initialBalance = initialBalance + amountDeposited;

            console.log("Amount Added Successfully");

            break;


        case 2:

            let amountWithdraw = parseInt(prompt("Enter Amount you want to Withdraw: "));

            if (initialBalance >= amountWithdraw) {

                initialBalance = initialBalance - amountWithdraw;

                console.log("Amount Withdrawn Successfully");

            } else {

                console.log("Insufficient Balance");

            }

            break;


        case 3:

            console.log("Your Balance is: " + initialBalance);

            break;


        case 4:

            console.log("Thank you for using our ATM!");

            break;


        default:

            console.log("Enter a Valid Number");

    }

    if (Userinput === 4) {

        break;

    }

}
