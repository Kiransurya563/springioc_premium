package spring_iocp.b;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestMobile {
	public static void main(String[] args) {
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("ioc.xml");
		Mobile mobile = (Mobile) applicationContext.getBean("m");
		mobile.insert();

	}
}
