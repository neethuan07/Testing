package Test;

import java.util.Scanner;

public class primeornot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int factors =0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0 )
			{
				factors++;
			}}
			if(factors==2)
			{
				System.out.println(num +" is a prime number");		
			}
			else
			{
				System.out.println(num +" is not a prime number");
			}
		
	}}