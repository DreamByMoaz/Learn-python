package main

import (
	"bufio"
	"fmt"
	"os"
	"strconv"
)

func parse(text string) (int, error) {
	return strconv.Atoi(text)
}

func main() {
	scanner := bufio.NewScanner(os.Stdin)
	for i := 0; i < 2; i++ {
		scanner.Scan()
		line := scanner.Text()
		n, err := parse(line)
		if err != nil {
			fmt.Println("Not a number")
		} else {
			fmt.Println(n * 2)
		}
	}
}
