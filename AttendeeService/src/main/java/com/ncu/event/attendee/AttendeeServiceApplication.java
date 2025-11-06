package com.ncu.event.attendee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan(basePackages = "com.ncu.event.attendee")
@EnableDiscoveryClient
public class AttendeeServiceApplication 
{
    public static void main(String[] args) 
    {
        SpringApplication.run(AttendeeServiceApplication.class, args);
    }
}