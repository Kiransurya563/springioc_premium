package spring_iocp.annotaion;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Jio implements Sim {

	public void use() {
		System.out.println("JIO SIM IS INSERTED");

	}

}
