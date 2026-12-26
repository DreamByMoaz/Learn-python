void main() {
  var nums = [3, 1, 2];
  nums.add(5);
  nums.add(10);
  print(nums.length);
  print(nums[0]);
  var total = 0;
  for (var x in nums) {
    total += x;
  }
  print(total);
  var ages = {'Ala': 20, 'Ola': 22};
  ages['Ela'] = 19;
  ages['Iga'] = 21;
  print(ages['Ola']);
  print(ages.containsKey('Ela'));
  print(ages.length);
}
