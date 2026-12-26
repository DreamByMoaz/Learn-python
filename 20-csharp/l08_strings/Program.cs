using System;

class Program
{
    static void Main()
    {
        string s = "Codespaces";
        Console.WriteLine(s.Length);
        Console.WriteLine(s[0]);
        Console.WriteLine(s.ToUpper());
        Console.WriteLine(s + "!");
        Console.WriteLine(s.Contains("th"));
        Console.WriteLine(s.Substring(1, 3));
    }
}
