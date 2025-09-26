package LabAssignment2;
import java.util.Scanner;
public class SquareOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc =new Scanner(System.in);
System.out.println("enter the number of terms:");
int n=sc.nextInt();
System.out.println("Square of numbers up to "+n+"terms:");
for(int i=1;i<=n;i++) {
	int square=i*i;
	System.out.println("square of "+i+"is : "+square);
}
	
	}

}
