package com.applicationproperty.applicationproperty;

import com.applicationproperty.applicationproperty.payment.PaymentGateway;
import org.springframework.boot.ApplicationContextFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ApplicationpropertyApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(ApplicationpropertyApplication.class, args);

		PaymentGateway gateway = context.getBean(PaymentGateway.class);

		System.out.println(gateway.getType());
		System.out.println(gateway.getRetryCount());
		System.out.println(gateway.isEnabled());
		System.out.println(gateway.getTimeOut());
	}

}
