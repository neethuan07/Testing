package Test;

import java.util.Scanner;

public class Largestamong3numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first number");
		int firstnumber = sc.nextInt();
		System.out.println("Enter the Second number");
		int Secondnumber = sc.nextInt();
		System.out.println("Enter the Third number");
		int Thirdnumber = sc.nextInt();
		int a=firstnumber,b=Secondnumber,c=Thirdnumber;
		if(a>b && a>c)
		{
			System.out.println("The largest number is "+a);
		}
		else if(b>a && b>c)
		{
			System.out.println("The largest number is "+b);
		}
		else 
		{
			System.out.println("The largest number is "+c);
		}
	}
}