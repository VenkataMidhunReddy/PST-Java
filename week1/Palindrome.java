package week1;

import java.util.Scanner;

class Palindrome {

    public int isPalinNum(int input1){
        int reversed = 0;
        int remainder = 0;
        int result = 0;
        int in = input1;

        while(input1 > 0) {
            remainder = input1 % 10;
            reversed = (reversed * 10) + remainder;
            input1 /= 10;
        }
        if(reversed == in) {
            result = 2;
        } else {
            result = 1;
        }
        return result;  
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Palindrome obj = new Palindrome();
        int res = obj.isPalinNum(num);

        if(res == 2) {
            System.out.println("Palindrome number");
        } else {
            System.out.println("Not a palindrome number");
        }
    }
}
