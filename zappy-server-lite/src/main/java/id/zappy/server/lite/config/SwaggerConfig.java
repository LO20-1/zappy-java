package id.zappy.server.lite.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The type Swagger config.
 */
@Configuration
public class SwaggerConfig {

    private static final String DEVELOPER_URL = "https://val.id";
    private static final String BEARER_SECURITY_SCHEMA_NAME = "bearerAuth";


    /**
     * Open api open api.
     *
     * @return the open api
     */
    @Bean
    OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info().title("Zappy Lite API Documents")
                        .description("Documents with Swagger 3")
                        .termsOfService(DEVELOPER_URL)
                        .version("1.0")
                        .contact(getContact())
                        .license(new License().name("valid").url(DEVELOPER_URL)))
                .components(new Components()
                        .addSecuritySchemes(
                                BEARER_SECURITY_SCHEMA_NAME,
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList(BEARER_SECURITY_SCHEMA_NAME));

    }

    private Contact getContact() {
        Contact contact = new Contact();
        contact.setName("valid");
        contact.setUrl(DEVELOPER_URL);
        contact.setEmail("team@val.id");
        return contact;
    }
}
