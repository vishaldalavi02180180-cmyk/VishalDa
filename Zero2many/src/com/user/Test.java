package com.user;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.model.Student;
import com.model.Techer;

public class Test {
	
	public static void main(String[] args) {
		Session ss=com.config.HibernateUtil.getSessionFactory().openSession();
		Transaction tx=ss.beginTransaction();
		
		Student s1=new Student();
		s1.setName("om");
		s1.setRollno(101);
		
		Student s2=new Student();
		s2.setName("Santosh");
		s2.setRollno(102); 
		
		Student s3=new Student();
		s3.setName("om");
		s3.setRollno(103);
		
		List<Student> al=new ArrayList<>();
		al.add(s1);
		al.add(s3);
		al.add(s2);
		
		Techer t=new Techer();
		t.settId(1);
		t.setTname("Techer 1");
		t.setSt(al);
		
		ss.persist(t);
	
		 tx.commit();
		
	}

}

