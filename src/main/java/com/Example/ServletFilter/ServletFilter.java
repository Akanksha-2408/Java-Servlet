package com.Example.ServletFilter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;
import java.io.PrintWriter;


public class ServletFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain filterChain)
            throws IOException, ServletException {

        String email = req.getParameter("email");
        String validEmail = "abc@gmail.com";
        PrintWriter out = res.getWriter();

        if (email == null || email.isEmpty()) {
            out.println("Email must not be empty");
            return;
        }

        if (email.equals("abc@gmail.com")) {
            System.out.println("request is here");
            req.setAttribute("email", email);
            req.getRequestDispatcher("/welcome.jsp").forward(req, res);
        } else {
            out.println("Invalid Email");
            return;
        }
    }

    @Override
    public void destroy() {

    }
}
