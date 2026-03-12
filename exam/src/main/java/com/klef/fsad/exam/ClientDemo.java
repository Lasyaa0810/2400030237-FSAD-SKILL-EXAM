package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{

public static void main(String[] args)
{

SessionFactory factory =
new Configuration().configure().buildSessionFactory();

Session session = factory.openSession();

Transaction tx = session.beginTransaction();

CustomerAccount c =
new CustomerAccount(
"Lasya",
"Customer Account",
new Date(),
"Active"
);

session.save(c);

tx.commit();

System.out.println("Record Inserted Successfully");

session.close();
factory.close();

}

}