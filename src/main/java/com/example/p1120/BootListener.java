package com.example.p1120;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@WebListener //@Component
public class BootListener implements ServletContextListener {

    public void contextInitialized(ServletContextEvent sce)  { 
         log.debug("부팅시 BootListener 동작");
    }

    public void contextDestroyed(ServletContextEvent sce)  { 
         
    }
	
}
