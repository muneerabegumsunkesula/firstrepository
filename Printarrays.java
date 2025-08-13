package arrays;

import java.util.Scanner;

public class Printarrays {

	public static void main(String[] args) {
		int a []=new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your array values: ");
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		for(int x:a) {
			System.out.println(x);
		}
		

}
}
