
package com.Servlet;

import java.io.*;
import jakarta.servlet.*;

public class MyServlet implements Servlet {

    @Override
    public void init(ServletConfig config)
            throws ServletException {

        System.out.println("Servlet Initialized");
    }

    @Override
    public void service(ServletRequest req,
                        ServletResponse res)
            throws ServletException, IOException {

        System.out.println("Service method called");
    }

    @Override
    public void destroy() {

        System.out.println("Servlet Destroyed");
    }

    @Override
    public ServletConfig getServletConfig() {

        return null;
    }

    @Override
    public String getServletInfo() {

        return "My First Servlet";
    }
}
