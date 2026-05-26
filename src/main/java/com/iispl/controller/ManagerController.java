package com.iispl.controller;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Session;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.select.SelectorComposer;

import com.iispl.security.RBACUtil;

public class ManagerController extends SelectorComposer<Component> {

    @Override
    public void doAfterCompose(Component comp) throws Exception {

        super.doAfterCompose(comp);

        Session session = Sessions.getCurrent();

        Integer userLoggedIn =
                (Integer) session.getAttribute("USER_ID");

        // If session is expired, redirect to login page
        if (userLoggedIn == null) {

            Executions.sendRedirect("/login.zul");
            return;
        }

        // Manager permission check
        RBACUtil.requireAnyPermission(
                "OUTWARD_ACCESS",
                "INWARD_ACCESS",
                "REPORTS_ACCESS",
                "OPERATOR_LIST_ACCESS",
                "SESSION_MANAGEMENT_ACCESS",
                "ESCALATION_QUEUE_ACCESS",
                "SETTINGS_ACCESS",
                "AUDIT_LOG_ACCESS"
        );
    }
}