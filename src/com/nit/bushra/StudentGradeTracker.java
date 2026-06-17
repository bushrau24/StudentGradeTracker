package com.nit.bushra;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker 
{

    static ArrayList<Student> students = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);


      public static void main(String[] args) 
        {


          int choice;


          do
          {


               System.out.println("\n========== STUDENT GRADE TRACKER ==========");
               System.out.println("1. Add Student");
               System.out.println("2. View All Students");
               System.out.println("3. Search Student By ID");
               System.out.println("4. Update Student Marks");
               System.out.println("5. Delete Student");
               System.out.println("6. Calculate Average Marks");
               System.out.println("7. Find Highest Marks");
               System.out.println("8. Find Lowest Marks");
               System.out.println("9. Generate Student Report");
               System.out.println("10. Exit");


               System.out.print("Enter Choice : ");

               choice = sc.nextInt();
               

switch(choice)
{

case 1:
addStudent();
break;


case 2:
viewStudents();
break;


case 3:
searchStudent();
break;


case 4:
updateMarks();
break;


case 5:
deleteStudent();
break;


case 6:
averageMarks();
break;


case 7:
highestMarks();
break;


case 8:
lowestMarks();
break;


case 9:
report();
break;


case 10:
System.out.println("Thank You");
break;


default:
System.out.println("Invalid Choice");

}


}
while(choice != 10);



}










static void addStudent()
{


System.out.print("Enter Student ID : ");

int id = sc.nextInt();

sc.nextLine();



System.out.print("Enter Student Name : ");

String name = sc.nextLine();



System.out.print("Enter Marks : ");

double marks = sc.nextDouble();




if(marks < 0 || marks > 100)
{

System.out.println("Invalid Marks");

return;

}



students.add(new Student(id,name,marks));


System.out.println("Student Added Successfully");

}




static void viewStudents()
{


if(students.isEmpty())
{

System.out.println("No Records Found");

return;

}



for(Student s : students)
{

s.display();

}


}





static void searchStudent()
{


System.out.print("Enter Student ID : ");

int id = sc.nextInt();




for(Student s : students)
{


if(s.getId()==id)
{

s.display();

return;

}


}



System.out.println("Student Not Found");


}







static void updateMarks()
{


System.out.print("Enter Student ID : ");

int id = sc.nextInt();




for(Student s : students)
{


if(s.getId()==id)
{


System.out.print("Enter New Marks : ");

double marks = sc.nextDouble();


s.setMarks(marks);


System.out.println("Marks Updated Successfully");

return;


}


}


System.out.println("Student Not Found");


}








static void deleteStudent()
{


System.out.print("Enter Student ID : ");

int id = sc.nextInt();




for(Student s : students)
{


if(s.getId()==id)
{


students.remove(s);


System.out.println("Student Deleted Successfully");

return;


}


}


System.out.println("Student Not Found");


}







static void averageMarks()
{


if(students.isEmpty())
{

System.out.println("No Data Available");

return;

}



double total=0;



for(Student s : students)
{

total += s.getMarks();

}



System.out.println(
"Average Marks : "+ total/students.size());


}








static void highestMarks()
{


Student temp = students.get(0);



for(Student s : students)
{


if(s.getMarks() > temp.getMarks())
{

temp=s;

}


}


System.out.println("Highest Marks:");

temp.display();


}









static void lowestMarks()
{


Student temp = students.get(0);



for(Student s : students)
{


if(s.getMarks() < temp.getMarks())
{

temp=s;

}


}



System.out.println("Lowest Marks:");

temp.display();


}










static void report()
{


System.out.println("\n========== REPORT ==========");



viewStudents();



System.out.println(
"Total Students : "+students.size());



averageMarks();


}



}	