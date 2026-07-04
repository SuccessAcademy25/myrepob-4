package jk.proj.com.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import jk.proj.com.Service.StudentIdNotFoundException;
import jk.proj.com.Service.StudentService;
import jk.proj.com.Service.impl.StudentServiceImpl;
import jk.proj.com.model.Address;
import jk.proj.com.model.Student;

public class StudentMgmtAppln {
	 
	public static void main(String[] args) throws StudentIdNotFoundException {
		System.out.println("********Main Start*********");
		// varivale decalartion
		Address add = new Address();
		StudentService stuService = new StudentServiceImpl();// DD
		Student stu1 = null;
		// 1.take input from user
		Scanner scan1 = new Scanner(System.in);//its use to take input from the user
		String mainMenu = ("  \n Select Option from the menu to perform the Operation: \n"
				+ "1. Add new Student entry\n"
				+ "2. Display all the Student\n"
				+ "3. Display the Student By Id\n"
				+ "4. Display Student By Name\n"
				+ "5. Display Student By Email\n"
				+ "6. Update the student Details\n"
				+ "7. Remove Student Entry by Id \n"
				+ "8. Exit\n");

		int menuChoice = 0;
		// start of do while loop
		do {
			System.out.println(mainMenu);
			menuChoice = scan1.nextInt();// 1 or 2 or 3 9

			while (menuChoice < 1 || menuChoice > 8) {
				System.out.print("\nError! Incorrect choice.\n");
				System.out.println(mainMenu);
				menuChoice = scan1.nextInt();
			}
		switch (menuChoice) {
		case 1:
			System.out.println("*************1.Add new Student entry***************");
			stu1=new Student();
			System.out.println(stu1);//default value by calling toString()
			stu1=smsUtils.setStudentInfo();//this will take user input and set values to student 
			System.out.println(stu1);//after setting data
			stuService.addStudentInfo(stu1);//controll will be transfer to 
			break;
		case 2:
			System.out.println("*************Display all the Student*************");
		     List<Student> stulist=stuService.searchAllStudent();
		    System.out.println("Stu List :"+stulist.size());//0
		    for(Student stu :stulist){
		    	System.out.println(stu);
		    }
			break;
		    
		case 3:
			System.out.println("************Display the Student By Id************");
			System.out.println("Enter student id to get the student detail:");
			int studentId = scan1.nextInt();
			List<Address> addList=new ArrayList();
			 Student stuObj=stuService.searchStudentById(studentId);
			 
			 System.out.println(stuObj);
			 if(stuObj!=null) {
			 addList=stuObj.getAddList();
			 for(Address  add1: addList) {
				 System.out.println(add1);
			 }
			 }else {
				 System.out.println("Student Id Not Found in database :"+studentId);
			 }
					 
			 
			break;
		case 4:
			System.out.println("***********Display the Student By Name**********");
			break;
		case 5:
			System.out.println("************Display the Student By email*********");
			System.out.println("Enter the emailId to get student details");
			break;
		case 6:
			System.out.println("***********Update the student Details************");
			break;
		case 7:
			System.out.println("**************Remove Student Entry****************");
			System.out.println("Enter student id to delete the details:");
			int stuId = scan1.nextInt();
			stuService.deleteStudentInfo(stuId);
			break;
		case 8:
			System.out.println("**************Exit****************");
			break;
		default:
			System.out.println("Warning! you have selected wrong choice!");
			break;
			
		}
			
		} while (menuChoice != 8); // End of do while loop

		System.out.println("Main End");

	}

}

