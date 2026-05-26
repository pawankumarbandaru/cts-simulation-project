package com.iispl.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.iispl.model.Permissions;
import com.iispl.model.Roles;
import com.iispl.model.Users;


public class HibernateUtil {
	private static final SessionFactory SESSION_FACTORY = build();
	
	private static SessionFactory build() {
		try {

            Configuration cfg = new Configuration();

            // Database Configuration
            cfg.setProperty("hibernate.connection.driver_class",
                    "org.postgresql.Driver");

            cfg.setProperty("hibernate.connection.url",
                    "jdbc:postgresql://localhost:5432/uitestingdb");

            cfg.setProperty("hibernate.connection.username",
                    "postgres");

            cfg.setProperty("hibernate.connection.password",
                    "Imageinfo@123");

            // Hibernate Properties
            cfg.setProperty("hibernate.dialect",
                    "org.hibernate.dialect.PostgreSQLDialect");

            cfg.setProperty("hibernate.show_sql",
                    "true");

            cfg.setProperty("hibernate.format_sql",
                    "true");

            cfg.setProperty("hibernate.hbm2ddl.auto",
                    "update");

            cfg.setProperty("hibernate.current_session_context_class",
                    "thread");

            // Annotated Entity Class
            cfg.addAnnotatedClass(Roles.class);
            cfg.addAnnotatedClass(Users.class);
            cfg.addAnnotatedClass(Permissions.class);

            return cfg.buildSessionFactory();

        } catch (Exception e) {

            e.printStackTrace();
            throw new RuntimeException("SessionFactory creation failed");
        }
	}
	
	public static SessionFactory getSessionFatory() {
		return SESSION_FACTORY;
	}
	
	public static void shutdown() {
		SESSION_FACTORY.close();
	}
}