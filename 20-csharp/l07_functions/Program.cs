using System;

class Program
{
    static int Add(int a, int b)
    {
        return a + b;
    }

    static int Subtract(int a, int b)
    {
        return a - b;
    }

    static bool IsEven(int n)
    {
        return n % 2 == 0;
    }

    static (int, int) MinMax(int a, int b)
    {
        if (a < b)
        {
            return (a, b);
        }
        return (b, a);
    }

    static void Main()
    {
        Console.WriteLine(Add(2, 3));
        Console.WriteLine(IsEven(4));
        var (low, high) = MinMax(7, 3);
        Console.WriteLine($"{low} {high}");
        Console.WriteLine(Subtract(10, 4));
    }
}
