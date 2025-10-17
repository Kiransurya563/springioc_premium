package spring_iocp.a;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestEmployee {
public static void main(String[] args) {
	//we are creating the object & inject the values
//	Employee employee=new Employee();
//	employee.setId(1);
//	employee.setName("abc");
//	System.out.println(employee);
	
	//loading xml file into container
	ApplicationContext applicationContext=new ClassPathXmlApplicationContext("ioc.xml");
	//getting the object by calling getBean()
	Employee employee1=(Employee) applicationContext.getBean("emp3");
	System.out.println(employee1);
	   
//	Employee employee2=(Employee) applicationContext.getBean("emp1");
//	System.out.println(employee2);
//	System.out.println(employee1==employee2);
	
}
}
