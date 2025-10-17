package spring_iocp.annotaion;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Primary
@Scope("prototype")
public class Airtel implements Sim {

	// @Override
	public void use() {
		// TODO Auto-generated method stub
		System.out.println("airtel sim is inserted");
	}
}
