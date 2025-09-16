package com.Example.SessionTracking;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

public class SessionServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        HttpSession session = req.getSession(true);

        String message;
        int count = (int)session.getAttribute("count");

        if(session.isNew() || count == 0){
            message = "Welcome to new Session !";
            count = 1;
        } else {
            message = "Welcome back !";
            count++;
        }

        session.setAttribute("count", count);

        long creationTime = session.getCreationTime();
        long lastAccessedTime = session.getLastAccessedTime();

        out.println(message);
        out.println("session.getId(): " + session.getId());
        out.println("creationTime: " + creationTime);
        out.println("lastAccessedTime: " + lastAccessedTime);
        out.println("count: " + count);

        session.invalidate();
    }
}
