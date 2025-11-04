package Test;

import java.util.Scanner;

public class Scannertest {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the Rollno");
		int Rollno = sc.nextInt();
		System.out.println("Enter the Name");
		String name =sc.next();
		System.out.println("Enter the Fee");
		double fee = sc.nextDouble(); 
		System.out.println("Rollno: "+ Rollno +"Your Name: "+ name +"Fee: "+ fee );
	}}