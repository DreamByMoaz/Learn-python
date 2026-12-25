with open("notes.txt", encoding="utf-8") as file:
    text = file.read()
print(len(text.splitlines()))
