package com.sai.main;

import java.util.Arrays;

import com.sai.comps.Demo;

public class ClassOperationsTest 
{
public static void main(String[] args) 
{
	Class cls = Demo.class;
	System.out.println("c1 object class name :"+cls.getClass());
	System.out.println(cls.getName()+" ....."+cls.getSimpleName() );
	System.out.println("cl object data :"+cls.toString());
	
	System.out.println("-----------------------------------");
	System.out.println("Demo class details :");
	System.out.println("class name:"+cls.getName());
	System.out.println("super class name:"+cls.getSuperclass());
	System.out.println("List of implemennted interface in Demo class :"+Arrays.toString(cls.getInterfaces()));
	System.out.println("List of method's in demo class :"+Arrays.toString(cls.getDeclaredMethods()));
	System.out.println("List of fields in demo class :"+Arrays.toString(cls.getDeclaredFields()));
	System.out.println("List the constructors in demo class :"+Arrays.toString(cls.getDeclaredConstructors()));


}
}
