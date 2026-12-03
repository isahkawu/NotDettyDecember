def secondLargest(numbers):

    largest = numbers[0]

   
    for count in range(len(numbers)):

        if numbers[count] > largest:

            largest = numbers[count]


    secondLargest = float('-inf')

   
    for count in range(len(numbers)):

        if numbers[count] < largest and numbers[count] > secondLargest:

            secondLargest = numbers[count]


    return secondLargest



numbers = [10, 5, 20, 8, 15, 3]

print("Second Largest Number:", secondLargest(numbers))
