package com.Driver1;


import java.io.Serializable;

import javax.persistence.Query;

import org.hibernate.Session;
		import org.hibernate.SessionFactory;
		import org.hibernate.Transaction;
		import org.hibernate.cfg.Configuration;
		import com.module.Customer;
		import com.module.CustomerDetail;



public class One_To_One {

			public static void main(String[] args) {
		

		Configuration config=null;
		SessionFactory sessionFactory = null;
		Session openSession = null;
		Transaction beginTransaction = null;

		try {
			config =new Configuration();
			config.configure();
			
			config.addAnnotatedClass(Customer.class);
			config.addAnnotatedClass(CustomerDetail.class);
			
			//Tran
			sessionFactory = config.buildSessionFactory();
			openSession =sessionFactory.openSession();
			
			beginTransaction = openSession.beginTransaction();
			
			//logic
			
			Customer c1 = new Customer(4,"Pradeep");
			CustomerDetail cd1 = new CustomerDetail(104,"pre@2020",945636933,"che");
			

			c1.setCustomerDetail(cd1);
			cd1.setCustomer(c1);
			
			Serializable save =openSession.save(c1);
			System.out.println(save);
			
		

//			Query q=openSession.createQuery("update customer set name= :name where id=:id");
//			q.setParameter("id", 1);
//			int row=q.executeUpdate();
//			System.out.println("Deleted row"+row);
//			
//			   String hql = "delete from cust where id = 1";
//			   Query query = openSession.createQuery(hql);
//			   int rows = query.executeUpdate();
//			   System.out.println("Deleted rows:" +rows);
	   
//			  String hql = null;
			 
//			c1.setCustomerDetail(cd1);
//			cd1.setCustomer(c1);
//			
//			Serializable save =openSession.save(c1);
//			System.out.println(save);
//			
			beginTransaction.commit();
		}
		finally {
		
			    if (openSession != null) {
			        openSession.close();
			    }
			    if (sessionFactory != null) {
			        sessionFactory.close();
			    }
			

		}


		}

		}


