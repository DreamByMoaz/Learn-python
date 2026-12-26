#include <algorithm>
#include <cctype>
#include <iostream>
#include <string>

int main() {
    std::string s = "Codespaces";
    std::cout << std::boolalpha;
    std::cout << s.size() << "\n";
    std::cout << s[0] << "\n";
    std::string upper = s;
    std::transform(upper.begin(), upper.end(), upper.begin(), ::toupper);
    std::cout << upper << "\n";
    std::cout << s + "!" << "\n";
    std::cout << (s.find("th") != std::string::npos) << "\n";
    std::cout << s.substr(1, 3) << "\n";
    return 0;
}
