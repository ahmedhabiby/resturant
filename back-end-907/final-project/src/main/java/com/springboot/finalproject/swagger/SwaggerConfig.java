package com.springboot.finalproject.swagger;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info=@Info(
                title = "Resturant App",
                description = "My Project",
                contact = @Contact(
                        name = "Eng Ahmed Mohamed Habiby",
                        email = "ahmednsra329@gmail.com"
                ),
                license = @License(
                        name = "My Resturant App",
                        url = "http://localhost:4200/"
                ),
                version = "1.0"

        )
)
public class SwaggerConfig {
}
