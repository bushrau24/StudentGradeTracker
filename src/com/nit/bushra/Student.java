package com.nit.bushra;

public class Student
{
	private int id;
	private String name;
	private double marks;
	
	public Student(int id, String name, double marks) 
	{
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	public int getId() 
	{
		return id;
	}

	public void setId(int id) 
	{
		this.id = id;
	}

	public String getName() 
	{
		return name;
	}

	public void setName(String name) 
	{
		this.name = name;
	}

	public double getMarks()
	{
		return marks;
	}

	public void setMarks(double marks)
	{
		this.marks = marks;
	}
	
	
	public String getGrade()
	{
		if(marks >= 90)
		{
			return "A";
		}
		else if(marks >= 75)
		{
			return "B";
		}
		else if(marks >= 60)
		{
			return "C";
		}
		else if(marks >= 40)
		{
			return "D";
		}
		else
		{
			return "F";
		}
		
		
	}
	public void display()
	{
		System.out.println(
				"ID : "+id+
				" | Name : "+name+
				" | Marks : "+marks+
				" | Grade : "+getGrade());
	}

}
