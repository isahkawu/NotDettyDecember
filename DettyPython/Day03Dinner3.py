
def reverseArray(numbers):

    reversed = []

    for index in range(len(numbers) - 1, -1, -1):

        reversed.append(numbers[index])

    return reversed


numbers = [5, 4, 3, 2, 1]

print(reverseArray(numbers))

