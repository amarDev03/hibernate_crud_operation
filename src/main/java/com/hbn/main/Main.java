package com.hbn.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.hbn.config.HibernateConfig;
import com.hbn.entity.Employee;

import jakarta.persistence.Query;

public class Main {

	public static void main(String[] args) {
		
		Employee e1 = new Employee();
		
		Session session = HibernateConfig.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
/*  --->  CREATED OPERATION	<---	*/
		
			Employee newEmp = new Employee();
			newEmp.setName("Amar Goswami");
			newEmp.setGender("Male");
			newEmp.setSalary(250000);
			session.persist(newEmp);
			System.out.println("--->  Record Created!");
		
/* ---> UPDATE OPERATION <---	*/
		
		Employee empToUpdate = session.get(Employee.class, 25);
		if (empToUpdate != null) {
			empToUpdate.setName("Amar Goswami");
			empToUpdate.setGender("Male");
			session.merge(empToUpdate);
			System.out.println("--->  Record Update!");
		}
		
/* ---> DELETE OPERATION <---	*/
		
		Employee empToDelete = session.get(Employee.class, 26);
		if(empToDelete != null) {
			session.remove(empToDelete);
			System.out.println("--->  Record Delete!");
		}
		
		tx.commit(); 
		
/* ---> READ OPERATION <--- */
        
        Query query = session.createQuery("from Employee", Employee.class);
        List<Employee> list = query.getResultList();
        
        System.out.println("\n----------------------------------------");
        System.out.println("ID\tNAME\t\tGENDER\tSALARY");
        System.out.println("----------------------------------------");
    
        for (Employee emp : list) {
            System.out.println(emp.getId() + "\t" + emp.getName() + "\t" + emp.getGender() + "\t" + emp.getSalary());
        }
        
        session.close();	
	}
}
