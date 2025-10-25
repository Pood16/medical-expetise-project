package org.medical.experties.enhanced_medical_tele_experties.listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.medical.experties.enhanced_medical_tele_experties.util.StaffInitializer;

@WebListener
public class ApplicationStartupListener implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Medical Tele-Expertise System starting up...");

        StaffInitializer staffInitializer = new StaffInitializer();
        staffInitializer.initializeStaff();
        
        System.out.println("Application startup completed");
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Medical Tele-Expertise System shutting down...");
    }
}