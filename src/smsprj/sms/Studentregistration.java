package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Studentregistration {

 static	private HashMap<Integer, Student> sms = new HashMap<Integer, Student>();
  static Scanner sc = new Scanner(System.in);
	
	void addStudent() {
		
		System.out.println("Enter Student Details");
		System.out.println("Enter student Id");
		int id=sc.nextInt();
		System.out.println("Enter student Name");
		String name=sc.next();
		System.out.println("Enter student USN");
		String usn=sc.next();
		System.out.println("Enter student sem");
		int sem=sc.nextInt();
		System.out.println("Enter student email");
		String email=sc.next();
		System.out.println("Enter student contact");
		long contact=sc.nextLong();
		System.out.println("Enter Department Details");
		int deptid=sc.nextInt();
		System.out.println("Enter Department Name");
		String deptname=sc.next();
		Dept dept=new Dept(deptid, deptname);
		Student std=new Student(id, name, usn, sem, email, contact, dept);
		if(!sms.containsKey(id))
		sms.put(id, std);
		else
			System.out.println("Student Already Registered");
		
	}
	void removestudent(int stdId) {
		System.out.println("Enter Student id");
		int stdid = sc.nextInt();
		if(sms.containsKey(stdid))
		{
			sms.remove(stdid);
			
		}
		else
			System.out.println("No student in that id");
	}
	Student searchStd(int stdid) {
		return sms.get(stdid);
	}
	Student searchbydept(String deptName) {
		return sms.get(deptName);
	}
	void printStd()
	{
		System.out.println(sms);
	}
	List<Student> searchByDept(String dept)
	{
		List<Student> l=new ArrayList<Student>();
		for(Student st :sms.values()) 
		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept));
				l.add(st);
		}
		return l;
	}
				
			
	public static void main(String[] args) {
		
		Studentregistration sms1 = new Studentregistration();
		Scanner in=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Student");
			System.out.println("2 Remove Student By Id");
			System.out.println("3 Search Student By Id");
			System.out.println("4 print Student");
			System.out.println("5 Search by dept");
			System.out.println("6 Exit");
			System.out.println("Enter your choice");
			int ch = in.nextInt();
			in.nextLine();
			switch(ch)
			{
			case 1:
			{
				sms1.addStudent();
				break;
			}
			case 2:
			{
				System.out.println("Enter the student");
				int id = in.nextInt();
				sms1.removestudent(id);
				break;
			}
			case 3:
			{
				System.out.println("search student by id");
				int id = in.nextInt();
				Student std=sms1.searchStd(id);
				if(std!=null)
				{
					System.out.println(std);
				}
				else {
					System.out.println("no student found");
					
				}
				break;
				
			}
			case 4:
			{
				sms1.printStd();
				break;
			}
			case 5:
			{
				System.out.println("search student by dept");
				String deptName = in.next();
				List<Student> std1=sms1.searchByDept(deptName);
				
				if(std1!=null)
				{
					for(Student st:std1) {
						System.out.println(st);
					}
					
				}break;
				
			}
			
			case 6:
			{
				System.out.println();
				System.exit(0);
				break;
			}
			}
			
			
		}
		
	}

}
