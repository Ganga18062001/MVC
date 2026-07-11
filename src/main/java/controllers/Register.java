package controllers;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name1");
        String email = request.getParameter("email1");
        String password = request.getParameter("password1");
        String city = request.getParameter("city1");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Registration Successful</h2>");
        out.println("<h3>Name : " + name + "</h3>");
        out.println("<h3>Email : " + email + "</h3>");
        out.println("<h3>Password : " + password + "</h3>");
        out.println("<h3>City : " + city + "</h3>");
    }
}