package com.iispl.service;

import java.util.Set;

import com.iispl.model.Users;

public interface LoginService {
	public Users login(String username, String password);
	
	public Set<String> getPermissionsByRole(String roleName);
}
