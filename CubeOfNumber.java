package LabAssignment2;
import java.util.Scanner;
public class CubeOfNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the number:");
		int number =sc.nextInt();
		int cube =number * number*number;
		
		System.out.println("cube of "+number + "is :"+cube);
		

	}

}
