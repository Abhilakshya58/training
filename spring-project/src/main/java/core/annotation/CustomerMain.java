package core.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CustomerMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext ctx = new ClassPathXmlApplicationContext("AnnotationBases.xml");
		Customer cust = ctx.getBean("cust",Customer.class);
		
		System.out.println(cust.getCode() + " " + cust.getName() + " " + cust.getAdr().getCity());

	}

}
