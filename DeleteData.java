
package com.Driver1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.module.Customer;
import com.module.CustomerDetail;

public class DeleteData {

    public static void main(String[] args) {

        Configuration config = null;
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction tx = null;

        try {
          
            config = new Configuration();
            config.configure();

            config.addAnnotatedClass(Customer.class);
            config.addAnnotatedClass(CustomerDetail.class);

            
            sessionFactory = config.buildSessionFactory();
            session = sessionFactory.openSession();

           
            tx = session.beginTransaction();

            Query q = session.createQuery("delete from Customer where id = :id");
            q.setParameter("id", 3);

            int result = q.executeUpdate();
            System.out.println("Deleted rows: " + result);

            tx.commit();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            if (session != null) {
                session.close();
            }
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }
}