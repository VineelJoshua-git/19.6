package com.vineel;
import org.hibernate.Session;
import org.hibernate.Transaction;
public class StudentDAO{
	public void saveStudent(Student student) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		session.persist(student);
		tx.commit();
		session.close();
	}
	public Student getStudentById(int id) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Student s=session.get(Student.class,id);
		session.close();
		return s;
	}
	public void updateStudent(Student s) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		session.merge(s);
		tx.commit();
		session.close();
	}
	public void deleteStudent(int id) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		Student s=session.get(Student.class,id);
		if(s!=null) {
			session.remove(s);
		}
		tx.commit();
		session.close();
		
	}
}