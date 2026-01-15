package com.madhava;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;

@WebServlet("/login")
public class Login extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Logindb ld=new Logindb();
            String uname=req.getParameter("uname");
            String password=req.getParameter("password");
            boolean res=ld.check(uname,password);
             if(res) {
                 HttpSession session = req.getSession();
                 session.setAttribute("uname", uname);
                 resp.sendRedirect("welcome.jsp");
             }
            else
            {
                System.out.println("Not present");
                resp.sendRedirect("login.jsp");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
}
