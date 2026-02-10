import java.util.Scanner;
class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter the number of testcases: ");
        int tests = input.nextInt();
        
        System.out.println("EVEN-1, PRIME-2, PALINDROME-3, ODD-4, COMPOSITE-5");
        
        for(int i = 0; i < tests; i++) {
            System.out.println("Enter the operation to execute: ");
            int operation = input.nextInt();
            
            System.out.println("Enter the number: ");
            int num = input.nextInt();
            
            int result = 0;
            
            if(operation == 1) {
                if(num % 2 == 0) {
                    System.out.println("EVEN");
                } else if(operation == 2) {
                    if(num > 0) {
                        result = 0;
                        if (num % 2 != 0 || num % 3 != 0) {
                            for (i = 5; i * i <= num; i = i + 6) {
                                if (num % i == 0 || num % (i + 2) == 0) {
                                    result = 1;
                                }   
                            }
                        }
                    }
                    if(result != 1) {
                        System.out.println("PRIME");
                    }
                } else if(operation == 3) {
                    int reversed = 0;
                    int remainder = 0;
                    int res = 0;
                    int in = num;
                    while(num > 0) {
                        remainder = num % 10;
                        reversed = (reversed * 10) + remainder;
                        num /= 10;
                    }
                    if(reversed == in) {
                        res = 1;
                    }
                    if(res == 1) {
                        System.out.println("PALINDROME");
                    }
                } else if(operation == 4) {
                    if(num % 2 != 0) {
                        System.out.println("ODD");
                    }
                } else if(operation == 5) {
                    
                }
            }
        }
        input.close();
    }
}