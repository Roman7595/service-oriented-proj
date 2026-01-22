package com.example.restImplementation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.hateoas.config.EnableHypermediaSupport;

@SpringBootApplication(
        scanBasePackages = {"com.example.restInterface", "com.example.restImplementation", "com.example.events"}
//        ,

//        exclude = {DataSourceAutoConfiguration.class}
)
@EnableHypermediaSupport(type = EnableHypermediaSupport.HypermediaType.HAL)
public class RestImplementationApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestImplementationApplication.class, args);
	}

}


//query{
//    ticketById(ticketId: 1){
//        number,
//                flight{
//            departureTime
//        }
//    }
//}
