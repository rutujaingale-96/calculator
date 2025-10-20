import java.util.*;
import java.io.*;
import java.lang.System;

class Calculator{
 
static int num1;
static int num2;
static char op;
    
    public static void main(String [] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter first Number:");
    num1=sc.nextInt();
    System.out.println("Enter second number:");
    num2=sc.nextInt();
    System.out.println("Enter Operator: + , - , / , *");
     op=sc.next().charAt(0);
     
   
    switch(op){
        case '+':
         addition();
         break;

          case '-':
         subtraction();
         break;

          case '/':
         division();
         break;

          case '*':
         multiplication();
         break;

         default:
         System.out.println("Enter valid operator..");
         

    }
    }
     static void addition(){
     int result=num1+num2;
        System.out.println(result);
    }
    
    static void subtraction(){
       int result=num1-num2;
        System.out.println(result);
    }
    
    static void division(){
       double result=num1/num2;
        System.out.println(result);
    }
    
   static  void multiplication(){
        int result=num1*num2;
        System.out.println(result);
    }
   
}
