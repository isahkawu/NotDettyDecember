import random

frequent = [0] * 13

for count in range(1, 36000001):

    face1 = 1 + random.randrange(6)

    face2 = 1 + random.randrange(6)

    sum = face1 + face2

    frequent[sum] += 1

print("Face\tFrequency")

for count in range(2, 13):

    print(count, "\t", frequent[count])
