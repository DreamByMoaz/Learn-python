def status(age):
    if age < 0:
        return "Error"
    if age > 17:
        return "Adult"
    return "Minor"
input = float(input())
print(status(input))
