package Test;

import java.util.Scanner;

public class calculatorusingswitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter the first number");
		int firstnumber=sc.nextInt();
		System.out.println("Enter the Second number");
		int Secondnumber=sc.nextInt();
		System.out.println("Choose the operator(+, -, *, /)");
		char operator =sc.next().charAt(0);
		int a=firstnumber; 
		int b= Secondnumber;		int c;
		switch(operator)
		{
		case '+':
			c=a+b;
		System.out.println(c);
		break;
		case '*':
			c=a*b;
		System.out.println(c);
		break;
		case '/':
			c=a/b;
		System.out.println(c);
		break;
		default:
			System.out.println("Invalid choice");	
			
	}}

}
