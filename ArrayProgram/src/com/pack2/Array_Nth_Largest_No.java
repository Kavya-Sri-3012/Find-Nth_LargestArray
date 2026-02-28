package com.pack2;

import java.util.Scanner;

public class Array_Nth_Largest_No {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter an array size");
		int size=sc.nextInt();
		int a[] =new int[size];
		System.out.println("enter an array one by one");
		for(int i=0;i<=a.length-1;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter a n value");
		int n=sc.nextInt();
		
		for(int i=0;i<=a.length-1;i++)
		{
			int count=0;
			for(int j=0;j<=a.length-1;j++)
			{
				if(a[j]>a[i])
				{
					count++;
				}
				
			}
			if(count==(n-1))
			{
				System.out.println(n+"th largest element in the array : "+a[i]);
		System.exit(0);
			}
		}

	}

}
