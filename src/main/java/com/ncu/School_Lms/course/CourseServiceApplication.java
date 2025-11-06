package com.ncu.School_Lms.course;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@ComponentScan(basePackages = "com.ncu.Event_Mgmt.event")
@EnableDiscoveryClient
public class CourseServiceApplication 
{
    public static void main(String[] args) 
    {
        SpringApplication.run(CourseServiceApplication.class, args);
    }
}