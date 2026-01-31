package com.auca.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String message;
        if (password.length() < 8) {
            message = "Hello " + username + ", your password is weak. Try a strong one.";
        } else {
            message = "Welcome " + username;
        }
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset='UTF-8'><title>Login Result</title>");
        out.println("<style>body{font-family:Arial;display:flex;justify-content:center;align-items:center;min-height:100vh;background:linear-gradient(135deg,#667eea 0%,#764ba2 100%)}.result-container{background:white;padding:40px;border-radius:10px;box-shadow:0 10px 25px rgba(0,0,0,0.2);text-align:center;max-width:500px}.message{font-size:24px;margin-bottom:30px;color:#333}.weak-password{color:#e74c3c}.welcome{color:#27ae60}button{padding:12px 30px;background:linear-gradient(135deg,#667eea 0%,#764ba2 100%);color:white;border:none;border-radius:5px;font-size:16px;cursor:pointer;margin:10px}</style>");
        out.println("</head><body><div class='result-container'>");
        
        if (password.length() < 8) {
            out.println("<div class='message weak-password'>" + message + "</div>");
        } else {
            out.println("<div class='message welcome'>" + message + "</div>");
        }
        
        out.println("<button onclick=\"window.location.href='login.html'\">Try Again</button>");
        out.println("<button onclick=\"window.location.href='index.html'\">Home</button>");
        out.println("</div></body></html>");
        out.close();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }
}
