package com.sai.comps;

public class Demo 
{
	private int a;
	private int b;
	Demo()
	{
		System.out.println("0-param:Demo.Demo()");
	}
	public Demo(int a, int b)
	{
		this.a = a;
		this.b=b;
		System.out.println("2 - param:Demo.Demo()");
	}
	public void m1()
	{
		System.out.println("Demo.m1()");
	}
	public void m2()
	{
		System.out.println("Demo.m2()");
	}
}
