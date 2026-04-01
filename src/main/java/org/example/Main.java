package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setSid(103);
        s1.setSname("Updated name _ Dheeru");
        s1.setTech("React");
        Configuration config = new Configuration();
        config.addAnnotatedClass(org.example.Student.class);
        config.configure(); // want to use a diff file name -> config.configure("file name");

        SessionFactory factory = config.buildSessionFactory();


        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        session.merge(s1); // if the row doesn't exist it inserts else updates the row

        transaction.commit();

        session.close();
        factory.close();

    }
}