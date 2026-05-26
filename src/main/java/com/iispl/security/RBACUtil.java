package com.iispl.security;

import java.util.Set;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Session;
import org.zkoss.zk.ui.Sessions;

public class RBACUtil {

    public static boolean hasPermission(String permission) {

        Session session = Sessions.getCurrent();

        if (session == null) {
            return false;
        }

        Set<String> permissions = (Set<String>) session.getAttribute("PERMISSIONS");

        return permissions != null && permissions.contains(permission);
    }

    // ALL permissions required
    public static void requirePermissions(String... permissions) {

        for (String permission : permissions) {

            if (!hasPermission(permission)) {

                Executions.sendRedirect("/accessDenied.zul");
                return;
            }
        }
    }

    // ANY ONE permission required
    public static void requireAnyPermission(String... permissions) {

        for (String permission : permissions) {

            if (hasPermission(permission)) {
                return;
            }
        }

        Executions.sendRedirect("/accessDenied.zul");
    }
}