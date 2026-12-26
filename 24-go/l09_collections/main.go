package main

import "fmt"

func main() {
	nums := []int{3, 1, 2}
	nums = append(nums, 5)
	nums = append(nums, 10)
	fmt.Println(len(nums))
	fmt.Println(nums[0])
	total := 0
	for _, x := range nums {
		total += x
	}
	fmt.Println(total)
	ages := map[string]int{"Ala": 20, "Ola": 22}
	ages["Ela"] = 19
	ages["Iga"] = 21
	fmt.Println(ages["Ola"])
	_, ok := ages["Ela"]
	fmt.Println(ok)
	fmt.Println(len(ages))
}
