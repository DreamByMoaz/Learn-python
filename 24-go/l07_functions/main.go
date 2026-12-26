package main

import "fmt"

func add(a int, b int) int {
	return a + b
}

func subtract(a int, b int) int {
	return a - b
}

func isEven(n int) bool {
	return n%2 == 0
}

func minMax(a int, b int) (int, int) {
	if a < b {
		return a, b
	}
	return b, a
}

func main() {
	fmt.Println(add(2, 3))
	fmt.Println(isEven(4))
	low, high := minMax(7, 3)
	fmt.Println(low, high)
	fmt.Println(subtract(10, 4))
}
