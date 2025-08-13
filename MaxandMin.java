package arrays;

import java.util.Scanner;

public class MaxandMin {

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
		for(int x:a) {
			System.out.println(x);
		}
		//tofind min 
		int min=a[0];
		for(int i =0;i<length;i++) {
			if(min>a[i]) {
				min=a[i];
			}
	
		}
		System.out.println("min: "+min);
		//for max
		int max=a[0];
		for(int i =0;i<length;i++) {
			if(max<a[i]) {
				max=a[i];
			}
			
	}
		System.out.println("max:"+max);

	}}
