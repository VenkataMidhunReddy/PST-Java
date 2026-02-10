package week1;


import java.util.Scanner;
public class SumUsingScanner {
	void methodSum(int a[]) {
		int sum = 0;
		for(int i = 0; i < a.length; i++) {
			sum += a[i];
		}
		System.out.println(sum);
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the number of elements: ");
		int n = input.nextInt();
		
		int arr[] = new int[n];
		System.out.println("Enter the elements of the array: ");
		
		for(int i = 0; i < n; i++) {
			arr[i] = input.nextInt();
		}
		
		SumUsingScanner in = new SumUsingScanner();
		in.methodSum(arr);

		input.close();
	}
}