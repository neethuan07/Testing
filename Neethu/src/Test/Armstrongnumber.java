package Test;

import java.util.Scanner;

public class Armstrongnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int originalnum= num;
		int sum=0;
		int digitcount= String.valueOf(num).length();
		while(num>0)
		{
			int digit =num%10;
			sum+=(int)Math.pow(digit, digitcount);
			num=num/10;
		}
			if(sum==originalnum)
			{
				System.out.println(originalnum+ " is an armstrong number");
			}
			else
			{
				System.out.println(originalnum+ " is not an armstrong number");
			}
				}}