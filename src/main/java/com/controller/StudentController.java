package com.controller;


	import java.util.Scanner;
//insert

	import com.pojo.Student;
	import com.service.service;

	public class StudentController {

////		"/register"
//		public void insertData() throws Exception {
//
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter ur ID");
//			int id = sc.nextInt();
//			sc.nextLine();
//			System.out.println("Enter ur name");
//			String name = sc.nextLine();
//
//			System.out.println("Enter ur city");
//			String city = sc.nextLine();
//
//			Student std = new Student(id, name, city);
//
//			service ss = new service();
//			ss.insertData(std);
//			System.out.println(std);
//			
//			sc.close();
//
//		}
//
//		public static void main(String[] args) throws Exception {
//			StudentController sc = new StudentController();
//			sc.insertData();
//		}
//		
//
//	}
//
//
////update
	
//
//		    public void updateData() throws Exception {
//
//		        Scanner sc = new Scanner(System.in);
//
//		        System.out.println("Enter your ID:");
//		        int id = sc.nextInt();
//		        sc.nextLine();
//
//		        System.out.println("Enter your name:");
//		        String name = sc.nextLine();
//
//		        System.out.println("Enter your city:");
//		        String city = sc.nextLine();
//
//		        Student std = new Student(id, name, city);
//
//		        service ss = new service();
//		        ss.updateData(std);
//
//		        System.out.println(std);
//		    }
//
//		    public static void main(String[] args) throws Exception {
//
//		        StudentController sc = new StudentController();
//		        sc.updateData();
//
//		    }
//		}
		//delete
		
		

		    public void deleteData() throws Exception {

		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter your ID:");
		        int id = sc.nextInt();

		        service ss = new service();
		        ss.deleteData(id);

		    }

		    public static void main(String[] args) throws Exception {

		        StudentController sc = new StudentController();
		        sc.deleteData();

		    }
		}
