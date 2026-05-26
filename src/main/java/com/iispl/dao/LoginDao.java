package com.iispl.dao;

import java.util.Set;

import com.iispl.model.Users;

public interface LoginDao {
	public Users login(String username, String password);
	
	public Set<String> getPermissionsByRole(String roleName);
}
