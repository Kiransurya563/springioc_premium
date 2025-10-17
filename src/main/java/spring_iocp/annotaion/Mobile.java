package spring_iocp.annotaion;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Mobile {

	@Autowired
	@Qualifier("airtel")
	private Sim sim;
	
	@Autowired
	ArrayList<Integer> arrayList;

	void insert() {
		sim.use();
	}
}
