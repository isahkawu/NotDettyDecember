
numbers = []


for counter in range(5):

    number = prompt(input("Enter number: "))
    numbers.append(number)



for counter in range(5):

    for count in range(numbers[counter]):

        print("*", end="")


