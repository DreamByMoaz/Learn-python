for text in ["abc", "0", "7"]:
    try:
        number = int(text)
    except ValueError:
        print("retry")
        continue
    if number <= 0:
        print("positive")
        continue
    break
print(number)
