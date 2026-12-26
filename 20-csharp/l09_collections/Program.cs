using System;
using System.Collections.Generic;

class Program
{
    static void Main()
    {
        var nums = new List<int> { 3, 1, 2 };
        nums.Add(5);
        nums.Add(10);
        Console.WriteLine(nums.Count);
        Console.WriteLine(nums[0]);
        int total = 0;
        foreach (int x in nums)
        {
            total += x;
        }
        Console.WriteLine(total);
        var ages = new Dictionary<string, int> { ["Ala"] = 20, ["Ola"] = 22 };
        ages["Ela"] = 19;
        ages["Iga"] = 21;
        Console.WriteLine(ages["Ola"]);
        Console.WriteLine(ages.ContainsKey("Ela"));
        Console.WriteLine(ages.Count);
    }
}
