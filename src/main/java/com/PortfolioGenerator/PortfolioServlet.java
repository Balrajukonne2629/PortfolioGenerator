package com.PortfolioGenerator;

import java.io.IOException;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class PortfolioServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
    {

       
        /* ===================== NORMAL PREVIEW FLOW ===================== */

        String name = req.getParameter("name");
        String number = req.getParameter("number");
        String email = req.getParameter("email");
        String git = req.getParameter("git");
        String linkedin = req.getParameter("linkedin");

        String role = req.getParameter("role");

        String education = req.getParameter("education");
        String projects = req.getParameter("projects");
        String skills = req.getParameter("skills");

        String experience = req.getParameter("experience");
        String summary = req.getParameter("summary");

        /* ===================== VALIDATIONS ===================== */

        if (role == null) {
            req.setAttribute("errorMessage", "Please select any role");
            req.getRequestDispatcher("index.jsp").forward(req, res);
            return;
        }

        if (name == null || name.length() == 0 ||
            number == null || number.length() == 0 ||
            email == null || email.length() == 0) {

            req.setAttribute("errorMessage", "Please fill the details");
            req.getRequestDispatcher("index.jsp").forward(req, res);
            return;
        }

        if (role.equals("professional")) {
            if (projects == null || projects.length() == 0 ||
                experience == null || experience.length() == 0 ||
                summary == null || summary.length() == 0 ||
                skills == null || skills.length() == 0) {

                req.setAttribute("errorMessage", "Please fill the mandorary details");
                req.getRequestDispatcher("index.jsp").forward(req, res);
                return;
            }
        }

        if (role.equals("student")) {
            if (education == null || education.length() == 0) {
                req.setAttribute("errorMessage", "Please fill the education details");
                req.getRequestDispatcher("index.jsp").forward(req, res);
                return;
            }
        }

        /* ===================== SET ATTRIBUTES ===================== */
        HttpSession session = req.getSession();

        session.setAttribute("name", name);
        session.setAttribute("number", number);
        session.setAttribute("email", email);
        session.setAttribute("role", role);
        if (git != null && git.length() != 0) {
            session.setAttribute("git", git);
        }

        if (linkedin != null && linkedin.length() > 0) {
            session.setAttribute("linkedin", linkedin);
        }

        if (role.equals("student")) {
        	session.setAttribute("education",education);

            if (projects != null && projects.length() != 0) {
                session.setAttribute("projects", projects);
            }

            if (skills != null && skills.length() != 0) {
                session.setAttribute("skills", skills);
            }

            RequestDispatcher rd = req.getRequestDispatcher("student.jsp");
            rd.forward(req, res);
            return;
        }

        if (role.equals("professional")) {

        	session.setAttribute("projects", projects);
            session.setAttribute("skills", skills);
            session.setAttribute("experience", experience);
            session.setAttribute("summary", summary);

            RequestDispatcher rd = req.getRequestDispatcher("professional.jsp");
            rd.forward(req, res);
            return;
        }

    }

    
}
