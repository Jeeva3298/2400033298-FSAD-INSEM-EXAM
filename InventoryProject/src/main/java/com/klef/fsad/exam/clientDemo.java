package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class clientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure().addAnnotatedClass(Inventory.class);
        SessionFactory sf = cfg.buildSessionFactory();

        // 1. INSERT OPERATION
        Session session1 = sf.openSession();
        Transaction t1 = session1.beginTransaction();
        
        Inventory item = new Inventory();
        item.setName("Laptop");
        item.setDescription("Electronics");
        item.setDate(new java.util.Date());
        item.setStatus("Available");
        
        session1.persist(item);
        t1.commit();
        System.out.println("Record Inserted!");
        session1.close();

        // 2. DELETE OPERATION (Replace '1' with an actual ID from your DB)
        Session session2 = sf.openSession();
        Transaction t2 = session2.beginTransaction();
        
        Inventory toDelete = session2.get(Inventory.class, 1); 
        if(toDelete != null) {
            session2.remove(toDelete);
            t2.commit();
            System.out.println("Record Deleted!");
        }
        session2.close();
        sf.close();
    }
}