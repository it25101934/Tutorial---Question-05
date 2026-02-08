class Calculator {
	
	// sum of two integer
	int sum(int a , int b){
		return a+b;
		
	}
	
	//multiply two integer
	int multiply(int a , int b){
		return a*b;
		
	}
	//square of an integer
	int square(int a){
		return a*a;
	}
}

public class Q5{
	public static void main(String[] args){
		
		Calculator calc = new Calculator();
		
	//Expression 1: (3*4+5*7)^2
	
	int part1 = calc.multiply(3,4);
	int part2 = calc.multiply(5,7);
	int sum1 = calc.sum(part1,part2);
	int result1 = calc.square(sum1);
	
	//Expression 2 : (4+7)^2 + (8+3)^2
	int sumA = calc.sum(4,7);
	int squareA = calc.square(sumA);
	
	int sumB = calc.sum(8,3);
	int squareB = calc.square(sumB);
	
	int result2 = calc.sum(squareA, squareB);
	
	System.out.println("Result of (3*4+5)^2 = " + result1);
	System.out.println("Result of (4+7)^2 + (8+3)^2 = " + result2);
	}
}