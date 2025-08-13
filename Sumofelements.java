package arrays;

import java.util.Scanner;

public class Sumofelements {

	public static void main(String[] args) {
		int a[];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your size of array: ");
		int length=sc.nextInt();
		a =new int[length];
		System.out.println("Enter your elements: ");
		for(int i =0;i<length;i++) {
			a[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<length;i++) {
			sum=sum+a[i];
		}
		
		System.out.println(sum);
		
		

	}

}
