package rest.stop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// telling springboot that this is a springboot application, and it starts the component scan in the rest stop package, it will load all the classes in sub packages as well, it looks for spring annotations 
@SpringBootApplication
public class RestStopApplication {
	
	
	public static void main(String[] args) {
		
	// this starts spring boot application
		SpringApplication.run(RestStopApplication.class, args);

	}

}
