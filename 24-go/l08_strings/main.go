package main

import (
	"fmt"
	"strings"
)

func main() {
	s := "Codespaces"
	fmt.Println(len(s))
	fmt.Println(string(s[0]))
	fmt.Println(strings.ToUpper(s))
	fmt.Println(s + "!")
	fmt.Println(strings.Contains(s, "th"))
	fmt.Println(s[1:4])
}
