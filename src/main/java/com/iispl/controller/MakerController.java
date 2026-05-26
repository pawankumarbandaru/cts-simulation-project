package com.iispl.controller;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Session;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.select.SelectorComposer;

import com.iispl.security.RBACUtil;

public class MakerController extends SelectorComposer<Component> {

    @Override
    public void doAfterCompose(Component comp) throws Exception {

        super.doAfterCompose(comp);

        Session session = Sessions.getCurrent();

        Integer userLoggedIn =
                (Integer) session.getAttribute("USER_ID");

        // If session expired
        if (userLoggedIn == null) {

            Executions.sendRedirect("/login.zul");
            return;
        }

        // Permission check
        RBACUtil.requireAnyPermission(
                "OUTWARD_ACCESS",
                "INWARD_ACCESS",
                "REPORTS_ACCESS"
        );
    }
}