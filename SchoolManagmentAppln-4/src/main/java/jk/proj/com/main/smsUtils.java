package jk.proj.com.main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import jk.proj.com.dao.StudentDao;
import jk.proj.com.dao.impl.StudentDaoImpl;
import jk.proj.com.model.Address;
import jk.proj.com.model.Student;

public class smsUtils {
	public static Scanner scan2 = new Scanner(System.in);//collect user input 
	public static int stu_id;
	public static String name;
	public static int age;
	public static String email;
	public static long contactNo;
	public static Date dob;
	
	public static int add_id;
	public static String lane;
	public static int pincode;
	public static int  houseNumber;
	public static String district;
	public static String states;
	
	static List<Address> lisfOfAdd=new ArrayList<Address>();
	StudentDao stuDao = new StudentDaoImpl();
	static Student stu =new Student();
	static Address adrs = new Address();
	
	public static Student setStudentInfo() {
		System.out.println("***2***START****smsUtils-setStudentInfo()*******************");
		Date crdate = new Date();//
		System.out.println("Enter the student's Information in the following format: ");
		System.out.println("Enter your Id : ");
		stu_id = scan2.nextInt();
		stu.setStudentId(stu_id);
		System.out.println("Enter your Name : ");
		name = scan2.next();
		stu.setName(name);
		System.out.println("Enter your age  : ");
		age = scan2.nextInt();
		stu.setAge(age);
		System.out.println("Enter your email Id : ");
		email = scan2.next();
		stu.setEmail(email);
		System.out.println("Enter your phone Number : ");
		contactNo = scan2.nextLong();
		stu.setPhoneNo(contactNo);
		stu.setCrdate(crdate);
		
		
		System.out.println("Enter the dob in the formate of dd/MM/yyyy : ");
		try {
			dob = new SimpleDateFormat("dd/MM/yyyy").parse(scan2.next());
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		stu.setDOB(dob);
		
		
		System.out.println("Enter  address id : ");
		add_id = scan2.nextInt();
		adrs.setAddId(add_id);
		System.out.println("Enter  lane : ");
		lane = scan2.next();
		adrs.setLane(lane);
		System.out.println("Enter pincode : ");
		pincode = scan2.nextInt();
		adrs.setPincode(pincode);
		System.out.println("Enter houseNumber : ");
		houseNumber = scan2.nextInt();
		adrs.setHouseNo(houseNumber);
		System.out.println("Enter district : ");
		district = scan2.next();
		adrs.setDistrict(district);
		System.out.println("Enter states : ");
		states = scan2.next();
		adrs.setStates(states);
		
		adrs.setCrdate(crdate);
		
		System.out.println(stu);
		
		lisfOfAdd.add(adrs);
		stu.setAddList(lisfOfAdd);
		System.out.println("*****Ends*****smsUtils-setStudentInfo()*******************");
		return stu;

	}
}
