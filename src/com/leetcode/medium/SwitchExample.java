package com.leetcode.medium;

import java.util.LinkedList;
import java.util.Scanner;
import java.lang.Math;

public class SwitchExample
{
    public int num1,num2,choice;
    Scanner sc=new Scanner(System.in);

    public static void main(String [] arg)
    {
        SwitchExample se=new SwitchExample();
        se.mtdinput();
    }

    public SwitchExample()
    {
        System.out.println("\n What feature you would like to witness\n");
        System.out.println("\n 1. Factorial of a Number");
        System.out.println("\n 2. Factorial of a Number using Recursion");
        System.out.println("\n 3. Armstrong Number");
        System.out.println("\n 4. Range of Prime Numbers");
        System.out.println("\n 5. Check if number is Prime or Not");
        System.out.println("\n 6. Fibonacci Series");
        System.out.print("\n Enter your choice: \t");
        choice=sc.nextInt();
    }

    public void mtdinput()
    {
        switch(choice)
        {
            case 1:
                System.out.println("*** Factorial of a Number ****");
                System.out.println("\n Enter the number for which factorial has to be determined: ");
                int num=sc.nextInt();
                long startTime = System.currentTimeMillis();
                Factorial(num);
                long stopTime = System.currentTimeMillis();
                long elapsedTime = stopTime - startTime;
                System.out.println("Total time taken to execute: "+elapsedTime);
                break;
            case 2:
                System.out.println("*** Factorial of a Number (Recursion method) ****");
                System.out.println("\n Enter the number for which factorial has to be determined: ");
                int number=sc.nextInt();
                long start_Time = System.currentTimeMillis();
                Factorial(number);
                long stop_Time = System.currentTimeMillis();
                long elapsed_Time = stop_Time - start_Time;
                System.out.println("Total time taken to execute: "+elapsed_Time);
                break;
            case 3:
                System.out.println("\n**Armstrong Number**\n");
                System.out.print("\n Enter the number to check whether Armstrong or Not: \t");
                int arm_num=sc.nextInt();
                Armstrong(arm_num);
                break;
            case 4:
                System.out.println("\n ** Prime Number with in provided Range ***");
                System.out.print("\n Enter the range: ");
                int range=sc.nextInt();
                PrimeNumberRange(range);
                break;
            case 5:
                System.out.println("\n ** Check if Number if Prime or not ***");
                System.out.println("\n Enter the number: ");
                int prime_num=sc.nextInt();
                primeNumber(prime_num);
                break;
            case 6:
                System.out.println("\n ** Fibonacci Series **");
                System.out.println("\n Enter the Range: ");
                int fib_range=sc.nextInt();
                fibonacci(fib_range);
                break;
            default:
                System.out.println("\nInvalid Option\n");
        }
    }
    public void Factorial(int num)
    {
        int fact=1;
        if (num<0)
            System.out.println("Factorial of negative number doesn't exist");
        else if(num==0)
            System.out.println("Factorial of 0 is 0");
        else if(num==1)
        {
            System.out.println("Factorial of 1 is 1");
        }
        else
        {
            for (int i=1;i<=num;i++)
            {
                fact=fact*i;
            }
            System.out.println(num+" Factorial is: "+fact);
        }
    }
    public int factorialRecursion(int num)
    {
        if (num<0)
            return 0;
        else if(num==0)
            return 0;
        else if(num==1)
            return 1;
        else
            return num*factorialRecursion(num-1);
    }
    public void Armstrong(int num)
    {
        //Number which is equal to sum of cubes of its digits. 153.
        int temp=num;
        int sum=0;
        if(num<0)
        {
            System.out.println("\nNegative Number can't be checked\n");
        }
        else if(num==0)
        {
            System.out.println("\n '0' is an Armstrong Number \n");
        }
        else
        {
            while(num>0)
            {
                int rem=num%10;
                num=num/10;
                sum=sum+(int)(Math.pow(rem,3));
            }
            if(temp==sum)
                System.out.println(temp+" is an Armstrong Number");
            else
                System.out.println(temp+" is not Armstrong Number");
        }
    }
    public void PrimeNumberRange(int range)
    {
        for(int num=1; num<range+1; num++)
        {
            boolean flag=true;
            for (int i=2; i<num;i++)
            {
                if(num%i==0)
                {
                    flag=false;
                    break;
                }
            }
            if(flag)
                System.out.print(num+",");
        }
    }
    public void primeNumber(int num)
    {
        int count=1;
        LinkedList<Integer> list = new LinkedList<>();
        if (num==0)
            System.out.println(num+" is not a prime number");
        else if (num ==2 || num==1)
            System.out.println(num+" is a prime number");
        else
        {
            int i=2;
            while(num>=i)
            {
                if(num%i==0)
                {
                    count++;
                    list.add(num);
                }
                i++;
            }
            if(count==2)
            {
                System.out.println(num+" is a prime");
            }
            if(count>2)
                System.out.println(num+" is not a Prime Number");
        }
    }
    public void fibonacci(int range)
    {
        int i=1;
        int n1=0;
        int n2=1;
        int temp=0;
        System.out.print(n1+","+n2+",");
        while(i<=range)
        {
            temp=n1+n2;
            n1=n2;
            n2=temp;
            System.out.print(temp+",");
            i++;
        }
    }
}
