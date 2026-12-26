int add(int a, int b) {
  return a + b;
}

int subtract(int a, int b) {
  return a - b;
}

bool isEven(int n) {
  return n % 2 == 0;
}

(int, int) minMax(int a, int b) {
  if (a < b) {
    return (a, b);
  }
  return (b, a);
}

void main() {
  print(add(2, 3));
  print(isEven(4));
  var (low, high) = minMax(7, 3);
  print('$low $high');
  print(subtract(10, 4));
}
