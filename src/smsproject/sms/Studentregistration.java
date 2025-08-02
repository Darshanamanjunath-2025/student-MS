package smsproject.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Studentregistration {
	
	static private HashMap<Integer, Student> sms = new HashMap<Integer, Student>();
	
	void addStudent() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Details");
		
		System.out.println("Enter Student ID");
		int stdID=sc.nextInt();
		
		System.out.println("Enter student Name");
		String stdName=sc.next();
		
		System.out.println("Enter student USN");
		String stdUSN=sc.next();
		
		System.out.println("Enter student Sem");
		int stdSem=sc.nextInt();
		
		System.out.println("Enter student Email");
		String stdEmail=sc.next();
		
		System.out.println("Enter student Contact");
		Long stdContact=sc.nextLong();
		
		System.out.println("Enter student Department ID");
		int deptID=sc.nextInt();
		
		System.out.println("Enter student Department");
		String deptName =sc.next();
		Dept dept= new Dept(deptID, deptName);
		
		Student std = new Student(stdID, stdName, stdUSN, stdSem, stdEmail, stdID, dept);
		
		if(!sms.containsKey(stdID))
			sms.put(stdID, std);
		else 
			System.out.println("Student Already Registered");	
	}
	
	void removestudent(int stdID) {
		
		if(sms.containsKey(stdID)){
			sms.remove(stdID);
		}
		else 
		
			System.out.println("No student");
	}
	Student searchStd(int stdID) {
		return sms.get(stdID);
	}
	void printStd() {
		System.out.println(sms);
	}
	List<Student> searchBydept(String dept){
		List<Student> l=new ArrayList<Student>();
		for(Student st:sms.values()) {
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept))
				l.add(st);
		}
		return l;
	}
	public static void main(String[] args) {
		Studentregistration s=new Studentregistration();
		Scanner in = new Scanner(System.in);
		while(true) {
			System.out.println("\n1 Add student");
			System.out.println("2 Remove Student by ID");
			System.out.println("3 Search Student by Id");
			System.out.println("4 Print Student");
			System.out.println("5 Search By Department");
			System.out.println("6 Exit");
			System.out.println("Enter your choice");
			int ch=in.nextInt();
			switch(ch) {
			case 1:
			{
				s.addStudent();
				System.out.println("student details added");
				break;
			}
			case 2:
			{
				System.out.println("Enter student ID");
				int id=in.nextInt();
				s.removestudent(id);
				System.out.println("Student is removed");
				break;
			}
			case 3:
			{
				System.out.println("Enter student ID");
				int id=in.nextInt();
				Student std=s.searchStd(id);
				if(std!=null)
				{
					System.out.println(std);
				}
				else
					System.out.println("No student found");
				break;
			}
			case 4:
			{
				s.printStd();
				break;
			}
			case 5:
			{
				System.out.println("Search By Deptarment");
				String deptName=in.next();
				List<Student> std1=s.searchBydept(deptName);
				if(std1!=null) {
					for(Student st:std1) {
						System.out.println(st);
				}
			}break;
			}
			case 6:
			{
				System.out.println("you have exited");
				System.exit(0);
				break;
			}
			
		}
		
	}

	}
}
