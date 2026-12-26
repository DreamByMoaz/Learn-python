#include <iostream>
#include <map>
#include <string>
#include <vector>

int main() {
    std::vector<int> nums = {3, 1, 2};
    nums.push_back(5);
    nums.push_back(10);
    std::cout << nums.size() << "\n";
    std::cout << nums[0] << "\n";
    int total = 0;
    for (int x : nums) {
        total += x;
    }
    std::cout << total << "\n";
    std::map<std::string, int> ages = {{"Ala", 20}, {"Ola", 22}};
    ages["Ela"] = 19;
    ages["Iga"] = 21;
    std::cout << ages["Ola"] << "\n";
    std::cout << std::boolalpha << (ages.count("Ela") > 0) << "\n";
    std::cout << ages.size() << "\n";
    return 0;
}
