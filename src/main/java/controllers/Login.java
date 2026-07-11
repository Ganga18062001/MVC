package controllers;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Login extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Fetch form data
        String email = req.getParameter("email1");
        String password = req.getParameter("password1");

        // Set response type
        resp.setContentType("text/html");

        // Print response
        PrintWriter out = resp.getWriter();

        out.println("<h2>Login Successful</h2>");
        out.println("<h3>Email : " + email + "</h3>");
        out.println("<h3>Password : " + password + "</h3>");
    }
}