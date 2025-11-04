package Test;

import java.util.Scanner;

public class FibonacciExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");

		int num=sc.nextInt();
		int a=0;
		int b=1;
		for(int i=1;i<=num;i++) 
			
		{ 
			System.out.println(a);
			int sum =a+b;
			a=b;
			b=sum;
		}}}