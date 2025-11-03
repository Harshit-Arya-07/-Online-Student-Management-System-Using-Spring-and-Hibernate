package com.example.studentmgmt;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

public class WebServer {
    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);
        File base = new File(".");
        Context ctx = tomcat.addContext("", base.getAbsolutePath());

        AnnotationConfigWebApplicationContext appCtx = new AnnotationConfigWebApplicationContext();
        appCtx.register(AppConfig.class, WebConfig.class);
        DispatcherServlet dispatcher = new DispatcherServlet(appCtx);

        Tomcat.addServlet(ctx, "dispatcher", dispatcher).setLoadOnStartup(1);
        ctx.addServletMappingDecoded("/", "dispatcher");

        tomcat.start();
        System.out.println("Web UI started on http://localhost:" + port);
        tomcat.getServer().await();
    }
}
