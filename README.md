📄 Portfolio Generator (Version 1)

A Java-based Resume Generator built using Servlets, JSP, JSTL, and CSS.
It allows users to create student or professional resumes, preview them live, and download them as PDFs.

🚀 Features

Role-based resume generation (Student / Professional)

Live resume preview using JSP and CSS

Session-based data handling

PDF download support (Version 1)

Clean UI with separate styling for form and resume

🛠️ Tech Stack

Java (Servlets)

JSP & JSTL

HTML & CSS

index.css – form UI styling

resume.css – resume layout styling

iText (PDF generation – Version 1)

Apache Tomcat

PortfolioGenerator/
├── index.jsp
├── student.jsp
├── professional.jsp
├── css/
│   ├── index.css
│   └── resume.css
├── PortfolioServlet.java
├── PDFServlet.java


🔄 How It Works

User enters details on the form

Resume is generated and previewed

User downloads the resume as a PDF

⚠️ Note (Version 1)

The PDF layout may slightly differ from the browser preview due to limitations of the PDF library used.
An exact browser-based PDF export is planned in a future version.

🔮 Future Enhancement

Pixel-perfect JSP → PDF using a browser-based PDF engine

👤 Author
