def countNegative(numbers):

    counter = 0

    for count in range(len(numbers)):

        if numbers[count] < 0:

            counter += 1

    return counter


numbers = [10, -5, 20, -8, 15, -3]

print("Number of Negative Numbers:", countNegative(numbers))
