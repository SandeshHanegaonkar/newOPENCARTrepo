package com.opencart.TestCases;

//package guru.springframework.blog.log4j2properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

public class Log4J2PropertiesConf  {
  public static Logger logger = LogManager.getLogger();
 @Test
  public void performSomeTask(){
      logger.debug("This is a debug message");
      logger.info("This is an info message");
      logger.warn("This is a warn message");
      logger.error("This is an error message");
      logger.fatal("This is a fatal message");
  }
}