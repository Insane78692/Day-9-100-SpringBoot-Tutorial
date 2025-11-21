package org.example.demo;

import org.example.Loose.UserServiceL;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context
                = new ClassPathXmlApplicationContext("ApplicationContextBean.xml");
        GreetingService gr
                = (GreetingService) context.getBean("myBean");
        gr.sayHello();

        UserServiceL userServiceLEmail =
                (UserServiceL) context.getBean("UserServiceLEmail");
        userServiceLEmail.NotifyUser("Hello whatsapp.... Email");

        UserServiceL userServiceLSMS = (UserServiceL) context.getBean("UserServiceLSMS");
        userServiceLSMS.NotifyUser("Hello whatsapp.... SMS");

    }
}
