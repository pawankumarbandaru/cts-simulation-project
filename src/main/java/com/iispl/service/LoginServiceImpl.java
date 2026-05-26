package com.iispl.service;

import java.security.MessageDigest;
import java.util.Set;

import com.iispl.dao.LoginDao;
import com.iispl.dao.LoginDaoImpl;

import com.iispl.model.Users;

public class LoginServiceImpl implements LoginService {

    // DAO Object
    private LoginDao loginDAO = new LoginDaoImpl();

    @Override
    public Users login(String username, String password) {

        try {

            // Null Validation
            if (username == null || password == null) {
                return null;
            }
            System.out.println(username+" "+password);
            // Call DAO Layer
            Users user = loginDAO.login(username, password);

            // User Not Found
            if (user == null) {
                return null;
            }
            
            // Entered Password is correct or not
            String hashedEntered = hashPassword(password);
            
        	if(!hashedEntered.equals(user.getPassword())) {
        		return null;
        	}

            // Role Validation
            if (user.getRole() == null) {
                return null;
            }

            // Role Name Validation
            if (user.getRole()
                    .getRoleName() == null) {
                return null;
            }

            // Status Validation
            if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
                return null;
            }           

            // Permission Validation
            if (user.getRole()
                    .getPermissions() == null) {
                return null;
            }

            // Successful Login
            return user;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

	@Override
	public Set<String> getPermissionsByRole(String roleName) {
		return loginDAO.getPermissionsByRole(roleName);
	}
	
	public String hashPassword(String plainPassword) throws Exception {
    	MessageDigest md = MessageDigest.getInstance("SHA-256");
    	
    	byte[] hashed = md.digest(plainPassword.getBytes("UTF-8"));
    	
    	StringBuilder sb = new StringBuilder();
    	for(byte b: hashed) {
    		sb.append(String.format("%02x", b));
    	}
    	return sb.toString();
    	
    }
}