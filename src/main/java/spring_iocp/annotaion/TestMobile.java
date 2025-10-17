package spring_iocp.annotaion;

import java.util.ArrayList;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestMobile {
public static void main(String[] args) {
	ApplicationContext applicationContext=new AnnotationConfigApplicationContext(MyConfig.class);
	Mobile mobile=(Mobile) applicationContext.getBean("mobile");
	mobile.insert();
	
}
}
