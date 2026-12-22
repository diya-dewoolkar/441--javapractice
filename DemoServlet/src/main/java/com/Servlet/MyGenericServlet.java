
package com.Servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/generic")
public class MyGenericServlet extends GenericServlet {

    @Override
    public void init() {
        System.out.println("Servlet initialized");
    }

    @Override
    public void service(ServletRequest req,
                        ServletResponse res)
            throws ServletException, IOException {

        System.out.println("Service method called");

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();

        out.println("<h1>Hello from GenericServlet</h1>");
    }

    @Override
    public void destroy() {
        System.out.println("Servlet destroyed");
    }
}
