package org.preetish;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

import java.io.File;

public class App {

    public static void main(String[] args) throws LifecycleException {

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);

        // REQUIRED: create docBase
        File docBase = new File("temp");
        if (!docBase.exists()) {
            docBase.mkdirs();
        }

        Context context = tomcat.addContext("", docBase.getAbsolutePath());

        Tomcat.addServlet(context, "HelloServlet", new Helloservlet());
        context.addServletMappingDecoded("/hello", "HelloServlet");

        // 🔴 THIS LINE IS MANDATORY IN EMBEDDED TOMCAT
        tomcat.getConnector();

        tomcat.start();
        System.out.println("✅ Tomcat started on port 8080");
        tomcat.getServer().await();
    }
}
