package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
        Alian aa=(Alian) context.getBean("Alian");
        System.out.println(aa.getAge());
        aa.getLaptop();
        aa.coad();
        aa.getComp();

        System.out.println( "Hello World!" );
    }
}
