package com.example;

import com.example.util.HibernateUtil;

public class App {
        public static void main( String[] args )
        {

            HibernateUtil.getSessionFactory().openSession();
        }

}
