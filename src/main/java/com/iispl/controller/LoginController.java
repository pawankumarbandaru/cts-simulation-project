package com.iispl.controller;

import java.util.Set;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Session;
import org.zkoss.zk.ui.Sessions;

import org.zkoss.zk.ui.select.SelectorComposer;

import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;

import org.zkoss.zul.Button;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;

import com.iispl.model.Users;
import com.iispl.service.LoginService;
import com.iispl.service.LoginServiceImpl;

public class LoginController extends SelectorComposer<Component> {

    private static final long serialVersionUID = 1L;

    @Wire
    private Textbox txtUsername;

    @Wire
    private Textbox txtPassword;

    @Wire
    private Button btnLogin;

    private LoginService loginService = new LoginServiceImpl();

    @Listen("onClick = #btnLogin")
    public void login() {

        String username = txtUsername.getValue().trim();

        String password = txtPassword.getValue().trim();

        if (username.isEmpty() || password.isEmpty()) {

            Messagebox.show("Username and Password required.");

            return;
        }

        Users user = loginService.login(username, password);

        if (user == null) {

            Messagebox.show("Invalid credentials.");

            return;
        }

        Session session = Sessions.getCurrent();

        // Store User Details
        session.setAttribute("USER_ID", user.getUserId());

        session.setAttribute("USERNAME", user.getUsername());

        String role = user.getRole().getRoleName();

        session.setAttribute("ROLE", role);

        // Store Permissions
        Set<String> permissions = loginService.getPermissionsByRole(role);

        session.setAttribute("PERMISSIONS", permissions);

        // Redirect Based On Role
        if ("MAKER".equalsIgnoreCase(role)) {

            Executions.sendRedirect("/maker-dashboard.zul");

        } else if ("CHECKER".equalsIgnoreCase(role)) {

            Executions.sendRedirect("/checker-dashboard.zul");

        } else if ("MANAGER".equalsIgnoreCase(role)) {

            Executions.sendRedirect("/manager-dashboard.zul");

        } else {

            Messagebox.show("Invalid role assigned.");
        }
    }
}