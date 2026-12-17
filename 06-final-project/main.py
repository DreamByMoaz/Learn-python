choice = ""

while choice != "0":
    print("\n1. Add")
    print("2. Subtract")
    print("3. Multiply")
    print("4. Divide")
    print("0. Exit")

    choice = input("Choose an option: ")

    if choice in ("1", "2", "3", "4"):
        a = float(input("First number: "))
        b = float(input("Second number: "))

        if choice == "1":
            print("Result:", a + b)
        elif choice == "2":
            print("Result:", a - b)
        elif choice == "3":
            print("Result:", a * b)
        elif choice == "4":
            if b == 0:
                print("Error: Cannot divide by zero.")
            else:
                print("Result:", a / b)
    elif choice != "0":
        print("Invalid option. Please try again.")
