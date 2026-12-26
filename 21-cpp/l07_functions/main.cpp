#include <iostream>
#include <utility>

int add(int a, int b) {
    return a + b;
}

int subtract(int a, int b) {
    return a - b;
}

bool is_even(int n) {
    return n % 2 == 0;
}

std::pair<int, int> min_max(int a, int b) {
    if (a < b) {
        return {a, b};
    }
    return {b, a};
}

int main() {
    std::cout << std::boolalpha;
    std::cout << add(2, 3) << "\n";
    std::cout << is_even(4) << "\n";
    auto [low, high] = min_max(7, 3);
    std::cout << low << " " << high << "\n";
    std::cout << subtract(10, 4) << "\n";
    return 0;
}
