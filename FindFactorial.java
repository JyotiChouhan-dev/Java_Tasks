import java.math.BigInteger;
import java.util.*;

class FindFactorial
{
	static BigInteger n;
	static BigInteger factorial= BigInteger.ONE;
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
		
        try {
            System.out.print("Enter a non-negative integer: ");
            
            if (!sc.hasNextBigInteger()) {
                System.out.println("Invalid input !");
                return;
            }

            n = sc.nextBigInteger();

            if (n.compareTo(BigInteger.ZERO) < 0) 
			{
                System.out.println("Negative numbers can't be accepted");
                return;
            }

            if (n.equals(BigInteger.ZERO)) 
			{
                System.out.println("Factorial of 0 is: 1");
                return;
            }
            
			System.out.println("Choice 1: Find Factorial using loop");
			System.out.println("Choice 2: Find Factorial using recursion");
			System.out.print("Enter your choice - ");
			int choice=sc.nextInt();
			
			if(choice == 1)
			{
				findFactorialByLoop();
                System.out.println("Factorial of " + n + " is:\n" + factorial);
			}
		    else if(choice == 2)
			{
				findFactorialByRecursion(BigInteger.ONE);
                System.out.println("Factorial of " + n + " is:\n" + factorial);
			}
			else
			{
				System.out.println("Invalid choice...");
			}
        } 
        catch (Exception e) 
		{
            System.out.println(e.getMessage());
        } 
    }
	static void findFactorialByLoop()
	{
		for (BigInteger i = BigInteger.ONE; i.compareTo(n) <= 0; i = i.add(BigInteger.ONE)) 
			{
                factorial = factorial.multiply(i);
            }
	}
	static void findFactorialByRecursion(BigInteger i)
	{
		if(i.compareTo(n)==1) return;
		factorial= i.multiply(factorial);
		findFactorialByRecursion(i.add(BigInteger.ONE));
	}
}
