package jbased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class BeanConfiguration {
	
	@Bean
	public Account getAccount() {
		Account acn = new Account();
		acn.setAccNo(1234);
		acn.setName("Fobiyaa");
		acn.setBalance(10);
		
		return acn;
		
	}
	
}
