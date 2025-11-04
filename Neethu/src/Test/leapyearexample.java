package Test;

import java.util.Scanner;

public class leapyearexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the year");
		int num=sc.nextInt();
		int year=num;
		if(year%4==0)
		{
			System.out.println(year + " is a leap year");
		}
		else
		{
			System.out.println(year + " is a not a leap year");
		}
	}

}
