package com.upskill.java_3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;

public class Array_Hashmap_Hashset_Hashtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Array stores multiple data using indexes
int age = 30;           						// Variable
int[] ageStorm = new int[]{25,30,18,28,32};   	//Array

// Array index  [0] [1] [2] [3] [4]

System.out.println("Student Age:"+ ageStorm[2]);
System.out.println("Total Student :"+ageStorm.length);

String[] nameStorm = new String []{ "Shahin", "Opy", "Md_Sharif", "Sabiha", "Anzia"};

System.out.println("Student Names:"+nameStorm[0]+","+""+nameStorm[1]+","+""+nameStorm[2]+","+""+nameStorm[3]+","+""+nameStorm[4]);
System.out.println("Total Students:"+nameStorm.length);

//Multi-dimensional Array
int[][] ageStorm2D = {{25,30,18,28,32}, {24,31,19,24}};

//[0][0] [0][1] [0][2] [0][3] [0][4]
//[1][0] [1][1] [1][2] [1][3] [1][4]

System.out.println("Student Age 2D:"+ageStorm2D[1][1]);

//HashMap store multiple data using key-value pair , implementation of Map Interface
HashMap<String, Integer> Student = new HashMap<String, Integer>();
Student.put("Anzia",25);
Student.put("Shahin", 30);
Student.put("Sharifuzzaman", 28);
Student.put("Opy", 26);


System.out.println("HashMap Student Age:" + Student.get("Opy"));

HashMap<String, String> Capital
	 = new HashMap<String, String>();

Capital.put("Washington D.C","USA");
Capital.put("Dhaka","Bangladesh");
Capital.put("Canberra", "Australia");

System.out.println("HashMap Capital:" +Capital.get("Dhaka"));

// HashTable store multiple data using key-value, no duplicate, also is synchronized (only one thread can be modified)

Hashtable<String, String> Region = new Hashtable<String, String>();
Region.put("BD","Asia");
Region.put("USA","America");

System.out.println("Region:" + Region.get("BD"));

//Hashset stores unordered collection of unique values, implementation of set interface

HashSet<String> car = new HashSet<String>();
car.add("BMW");
car.add("Toyota");
car.add("Audi");
car.add("BMW");

System.out.println("Car:"+ car);


}}
