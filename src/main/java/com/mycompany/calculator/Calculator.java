/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculator;

/**
 *
 * @author Student
 */
import java.util.Scanner;
public class Calculator{ 

    public static void main(String[] args){
        //variables declaration
        int x;
        int y;
        int sum;
        int diff;
        int mult;
        int div;
        //input
        Scanner sc = new Scanner(System.in);//create an object that reads user input from the keyboard.
        System.out.print("Entre the first number: ");
        x = sc.nextInt();//read an integer from the user and store it in the variable x.
        System.out.print("entre the second number: ");
        y = sc.nextInt();
        //call to sum method
        sum = sum(x, y);
        diff=diff(x,y);
        mult=mult(x,y);
        div=div(x,y);
        //output
        System.out.println("the sum of two number x and y is: " + sum);
        System.out.println("the difference of two number x and y is: " + diff);
        System.out.println("the multiplication of two number  x and y is: " + mult);
        if(y==0){
        System.out.println("division by zero is not allowed");
            
        }
        System.out.println("the division of two number x and y is: " + div);
         
    }   
    //method that calculates the sum
    public static int sum(int a, int b)
    {
        int sum = a + b;
        return sum;
    }   
    //method that calculates the difference
    public static int diff(int a, int b)
    {
        int diff = a + b;
        return diff;
    }          
    //method that calculates the multiplication
    public static int mult(int a, int b)
    {
        int mult = a + b;
        return mult;
    }
 
    //method that calculates the division
    public static int div(int a, int b)
    {
        int div = a + b;
        return div;
    }
}
        
       
            
        
   
    
           