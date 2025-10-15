package com.practica.numerosOrdenados;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NumerosOrdenadosApplication {

	public static void main(String[] args) {
		SpringApplication.run(NumerosOrdenadosApplication.class, args);
	}
	@Bean
	public ServletRegistrationBean<MiServlet> miServletRegristration(){
		ServletRegistrationBean<MiServlet> registrationBean = new ServletRegistrationBean<>(new MiServlet(), "/endpoint");
		return registrationBean;
	}

}
