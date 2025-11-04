package Test;

import java.util.Scanner;

public class Palindromeexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		int original=num;
		int reverse=0;
		while(num!=0)
		{
			int digit = num%10;
			reverse=reverse*10+digit;
			num=num/10;
			
		}
		if(original==reverse)
		{
			System.out.println(original + " is a paliandrome");}
		else
		{
			System.out.println(original + " is not a paliandrome");
		}
			}

}
