package com.klef.fsad2.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {
	    public static void main(String[] args) 
	    {
	        // Hibernate Configuration
	        Configuration cfg = new Configuration();
	        cfg.configure("hibernate.cfg.xml");
	        cfg.addAnnotatedClass(Project.class);

	        SessionFactory factory = cfg.buildSessionFactory();
	        Session session = factory.openSession();

	        Scanner sc = new Scanner(System.in);

	        // ===== INSERT OPERATION =====
	        System.out.println("Enter Project Name:");
	        String name = sc.nextLine();

	        System.out.println("Enter Description:");
	        String desc = sc.nextLine();

	        System.out.println("Enter Status:");
	        String status = sc.nextLine();

	        Project p = new Project(name, desc, new Date(), status);

	        Transaction tx = session.beginTransaction();
	        session.save(p);
	        tx.commit();

	        System.out.println("Inserted Successfully! Generated ID: " + p.getId());

	        // ===== VIEW OPERATION =====
	        System.out.println("\nEnter ID to View:");
	        int id = sc.nextInt();

	        Project proj = session.get(Project.class, id);

	        if(proj != null)
	        {
	            System.out.println("\nProject Details:");
	            System.out.println("ID: " + proj.getId());
	            System.out.println("Name: " + proj.getName());
	            System.out.println("Description: " + proj.getDescription());
	            System.out.println("Date: " + proj.getDate());
	            System.out.println("Status: " + proj.getStatus());
	        }
	        else
	        {
	            System.out.println("Project Not Found!");
	        }

	        session.close();
	        factory.close();
	        sc.close();
	    }
	}
