package spring_iocp.annotaion;

import java.util.ArrayList;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "")
public class MyConfig {

	@Bean
	public ArrayList<Integer> abc() {
		return new ArrayList<Integer>();
	}

}
