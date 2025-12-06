import java.util.Scanner;
public class Calculator {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome to simple Java calculator");
		System.out.println("enter the first number");
         double num1=sc.nextDouble();
         System.out.println("Enter the second number");
         double num2=sc.nextDouble();
         System.out.println("Choose the operation(+,-,*,/);");
         char op=sc.next().charAt(0);
         double result = 0;
         switch(op) {
         case '+':result=num1+num2;break;
         case '-':result=num1-num2;break;
         case '*':result=num1*num2;break;
         case '/':
        	 if(num2!=0) result=num1/num2;
        	 else {
        		 System.out.println("Cannot divide a number by zero");
        	 }
        	 break;
        	 default:System.out.println("Invalid Operation");return;
         }
         System.out.println("Result:"+result);
         }
         
        	 
}
		
	


