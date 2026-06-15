package com.va.week6.servlet;

import java.io.IOException;

import com.va.week6.dao.UserDao;
import com.va.week6.model.UserModel;
import com.va.week6.util.HashUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;



@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        String Rpassword =
                request.getParameter("Rpassword");

        String mobile =
                request.getParameter("mobile");

        String email =
                request.getParameter("email");

        if(username.equals("") ||
           password.equals("") ||
           mobile.equals("") ||
           email.equals("")) {

            response.sendRedirect("RegisterPage.jsp");
            return;
        }

        if(!password.equals(Rpassword)) {

            response.sendRedirect("RegisterPage.jsp");
            return;
        }

        String md5Password =
                HashUtil.getMD5(password);

        UserModel user =
                new UserModel();

        user.setUsername(username);
        user.setPassword(md5Password);
        user.setMobile(mobile);
        user.setEmail(email);

        UserDao dao =
                new UserDao();

        int status =
                dao.insertUser(user);

        if(status > 0) {

            response.sendRedirect(
                    "success.jsp");

        } else {

            response.sendRedirect(
                    "RegisterPage.jsp");
        }
    }
}