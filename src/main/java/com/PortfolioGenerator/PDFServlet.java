package com.PortfolioGenerator;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.html2pdf.ConverterProperties;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class PDFServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // Safety check
        if (session == null || session.getAttribute("role") == null) {
            res.sendRedirect("index.jsp");
            return;
        }

        String role = (String) session.getAttribute("role");
        String jsp;

        if ("student".equals(role)) {
            jsp = "/student.jsp";
        } else {
            jsp = "/professional.jsp";
        }
        req.setAttribute("isPdf", true);
        // Render SAME JSP again (using session data)
        String html = renderJspToHtml(req, res, jsp);

        res.setContentType("application/pdf");
        res.setHeader("Content-Disposition", "attachment; filename=resume.pdf");

        ConverterProperties props = new ConverterProperties();
        props.setBaseUri(req.getServletContext().getRealPath("/"));

        HtmlConverter.convertToPdf(html, res.getOutputStream(), props);
    }

    // ===== JSP → HTML =====
    private String renderJspToHtml(HttpServletRequest req, HttpServletResponse res, String jspPath)
            throws ServletException, IOException {

        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);

        HttpServletResponseWrapper wrapper =new HttpServletResponseWrapper(res) 
        {
                @Override
                public PrintWriter getWriter()
                  {
                      return pw;
                  }
         };

        RequestDispatcher rd = req.getRequestDispatcher(jspPath);
        rd.include(req, wrapper);

        pw.flush();
        return sw.toString();
    }
}
