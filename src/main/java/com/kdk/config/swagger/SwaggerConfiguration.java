package com.kdk.config.swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 * <pre>
 * -----------------------------------
 * 개정이력
 * -----------------------------------
 * 2024. 6. 7. kdk	최초작성
 * </pre>
 *
 *
 * @author kdk
 */
@Configuration
public class SwaggerConfiguration {

	@Bean
	public SwaggerProperties swaggerProperties() {
		return new SwaggerProperties();
	}

	@Bean
	public OpenAPI openAPI(SwaggerProperties swaggerProperties) {
		return new OpenAPI()
			.info(apiInfo(swaggerProperties));
	}

	private Info apiInfo(SwaggerProperties swaggerProperties) {
		return new Info()
				.version(swaggerProperties.getVersion())
				.title(swaggerProperties.getTitle())
				.description(swaggerProperties.getDescription());
	}

}