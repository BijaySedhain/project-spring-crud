package com.practice;

import com.practice.controller.UserController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class ProjectSpringCrudApplication {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(ProjectSpringCrudApplication.class);

        UserController controller = context.getBean(UserController.class);

        controller.createUser("Sam");
        controller.createUser("Ram");
        controller.createUser("Tam");
        controller.ListUsers();

    }

}
