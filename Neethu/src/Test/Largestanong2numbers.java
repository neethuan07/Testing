package Test;

import java.util.Scanner;

public class Largestanong2numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first number");
		int firstnumber = sc.nextInt();
		System.out.println("Enter the Second number");
		int Secondnumber = sc.nextInt();
		int a=firstnumber,b=Secondnumber;
		
		if(a>b)
			
		{
			System.out.println("The largest number is "+a);
		}
		else 
		{
			System.out.println("The largest number is "+b);
		}

	}

}
