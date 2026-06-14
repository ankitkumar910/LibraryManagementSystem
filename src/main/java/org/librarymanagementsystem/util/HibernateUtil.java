package org.librarymanagementsystem.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private  static  SessionFactory factory = null;
    static {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

        factory = configuration.buildSessionFactory();
    }

    public static Session getSession(){

        if(factory == null) return null;
        Session session = factory.openSession();
        return session;
    }
}
