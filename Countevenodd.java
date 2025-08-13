package arrays;

import java.util.Scanner;

public class Countevenodd {

	public static void main(String[] args) {
		int even =0;
		int odd=0;
		int a[];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your size of array: ");
		int length=sc.nextInt();
		a =new int[length];
		System.out.println("Enter your elements: ");
		for(int i =0;i<length;i++) {
			a[i]=sc.nextInt();
		}
		for(int x:a) {
			System.out.println(x);
		}
		for(int i =0;i<length;i++) {
			if(a[i]%2==0) {
				even++;
				
			}
		}
		System.out.println("even values: "+even);
		for(int i =0;i<length;i++) {
			if(a[i]%2!=0) {
				odd++;
				
			}
		}
		System.out.println("odd values: "+odd);

	}

}
