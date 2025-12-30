package org.preetish;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class Helloservlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        System.out.println("✅ In servlet");
        res.setContentType("text/html");
        PrintWriter out =res.getWriter();
        out.println("<h1><b>Hello Embedded Tomcat 9</b></h1>");
    }
}
