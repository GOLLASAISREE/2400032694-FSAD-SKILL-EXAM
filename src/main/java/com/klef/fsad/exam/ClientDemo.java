package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Project p = new Project();

        p.setName("Sai");
        p.setDescription("s");
        p.setDate("20-24-2028");
        p.setStatus("Good");

        session.save(p);

        tx.commit();

        System.out.println("Project Inserted Successfully");

        // Fetch using inserted ID
        Project pr = session.get(Project.class, p.getId());

        System.out.println("Project ID: " + pr.getId());
        System.out.println("Project Name: " + pr.getName());
        System.out.println("Description: " + pr.getDescription());
        System.out.println("Date: " + pr.getDate());
        System.out.println("Status: " + pr.getStatus());

        session.close();
        sf.close();
    }
}