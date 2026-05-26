package com.iispl.dao;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.iispl.model.Users;
import com.iispl.util.HibernateUtil;

public class LoginDaoImpl implements LoginDao {

    @Override
    public Users login(String username, String password) {

        Transaction transaction = null;

        Users user = null;

        try (
                Session session = HibernateUtil
                                	.getSessionFatory()
                                	.openSession()
        ) {

            transaction = session.beginTransaction();

            String hql =
            	    "SELECT DISTINCT u " +
            	    "FROM Users u " +
            	    "JOIN FETCH u.role r " +
            	    "LEFT JOIN FETCH r.permissions " +
            	    "WHERE u.username = :username";

            Query<Users> query = session.createQuery(hql, Users.class);

            query.setParameter("username", username);

            user = query.uniqueResult();

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            e.printStackTrace();
        }

        return user;
    }
    
    @Override
    public Set<String> getPermissionsByRole(String roleName) {

        Session session = HibernateUtil.getSessionFatory().openSession();

        String hql =
        	    "select p " +
        	    "from Roles r join r.permissions p " +
        	    "where r.roleName = :roleName";

        List<String> list = session.createQuery(hql, String.class)
                					.setParameter("roleName", roleName)
                					.getResultList();

        session.close();

        return new HashSet<>(list);
    }
}