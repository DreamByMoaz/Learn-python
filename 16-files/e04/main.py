
total = 0
with open("data/numbers.txt", encoding="utf-8") as file:
    for line in file:
        total += int(line)
print(total)