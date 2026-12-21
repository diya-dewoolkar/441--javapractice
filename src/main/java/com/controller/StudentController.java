
package com.controller;

import java.util.Scanner;

import com.pojo.Student;
import com.service.service;

public class StudentController {

    Scanner sc = new Scanner(System.in);
    service ss = new service();

    // Insert
    public void insertData() throws Exception {

        System.out.println("Enter your ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your city:");
        String city = sc.nextLine();

        Student std = new Student(id, name, city);

        ss.insertData(std);

        System.out.println("Student inserted successfully");
        System.out.println(std);
    }

    // Update
    public void updateData() throws Exception {

        System.out.println("Enter your ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your city:");
        String city = sc.nextLine();

        Student std = new Student(id, name, city);

        ss.updateData(std);

        System.out.println("Student updated successfully");
        System.out.println(std);
    }

    // Delete
    public void deleteData() throws Exception {

        System.out.println("Enter your ID:");
        int id = sc.nextInt();

        sc.close();

        ss.deleteData(id);
    }

    public static void main(String[] args) throws Exception {

        StudentController sc = new StudentController();

        // Call the operation you want to perform
        sc.insertData();
        sc.updateData();
        sc.deleteData();
    }
}
