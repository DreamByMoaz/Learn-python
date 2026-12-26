import 'dart:io';

int? parse(String text) {
  try {
    return int.parse(text);
  } on FormatException {
    return null;
  }
}

void main() {
  for (var i = 0; i < 2; i++) {
    var line = stdin.readLineSync() ?? '';
    var n = parse(line);
    if (n == null) {
      print('Not a number');
    } else {
      print(n * 2);
    }
  }
}
