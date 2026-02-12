package com.appmongoservice.config;

import com.fasterxml.classmate.TypeResolver;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.data.domain.Pageable;
import springfox.documentation.builders.*;
import springfox.documentation.schema.AlternateTypeRule;
import springfox.documentation.schema.AlternateTypeRuleConvention;
import springfox.documentation.schema.AlternateTypeRules;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import java.lang.reflect.Type;
import java.net.URI;
import java.security.Principal;
import java.util.Arrays;
import java.util.List;

@Configuration
@EnableConfigurationProperties(SwaggerConfigurationProperties.class)
public class SwaggerConfig {

  public static final String SWAGGER_DEFAULT_PATH = "/v2/api-docs";

  private SwaggerConfigurationProperties swaggerConfigurationProperties;

  private TypeResolver typeResolver;

  public SwaggerConfig(SwaggerConfigurationProperties swaggerConfigurationProperties, TypeResolver typeResolver) {
    this.swaggerConfigurationProperties = swaggerConfigurationProperties;
    this.typeResolver = typeResolver;
  }

  @Bean
  public Docket productApi() {
    String basePackage = "com.appmongoservice";
    if (swaggerConfigurationProperties != null && swaggerConfigurationProperties.getBasePackage() != null) {
      basePackage = swaggerConfigurationProperties.getBasePackage();
    }

    return new Docket(DocumentationType.SWAGGER_2)
        .ignoredParameterTypes(Principal.class)
        .select()
        .apis(RequestHandlerSelectors.basePackage(basePackage))
        .paths(PathSelectors.any())
        .build()
        .apiInfo(metaData());
  }

  private ApiInfo metaData() {
    if (swaggerConfigurationProperties == null || swaggerConfigurationProperties.getApiInfo() == null) {
      return ApiInfo.DEFAULT;
    }

    SwaggerConfigurationProperties.ApiInfo apiInfo = swaggerConfigurationProperties.getApiInfo();
    String title = apiInfo.getTitle() != null ? apiInfo.getTitle() : "API Title";
    String description = apiInfo.getDescription() != null ? apiInfo.getDescription() : "API Description";
    String version = apiInfo.getVersion() != null ? apiInfo.getVersion() : "1.0";

    springfox.documentation.service.Contact contact = ApiInfo.DEFAULT_CONTACT;
    if (apiInfo.getContact() != null) {
      contact = apiInfo.getContact().toContact();
    }

    return new ApiInfoBuilder()
        .title(title)
        .description(description)
        .version(version)
        .contact(contact)
        .build();
  }

  @Bean
  public AlternateTypeRuleConvention pageableConvention(
      final TypeResolver resolver) {
    return new AlternateTypeRuleConvention() {

      @Override
      public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
      }

      @Override
      public List<AlternateTypeRule> rules() {
        return Arrays.asList(
            AlternateTypeRules.newRule(resolver.resolve(Pageable.class), resolver.resolve(pageableMixin())),
            AlternateTypeRules.newRule(resolver.resolve(URI.class), resolver.resolve(String.class)));
      }
    };
  }

  private Type pageableMixin() {
    return new AlternateTypeBuilder()
        .fullyQualifiedClassName(
            String.format("%s.generated.%s",
                Pageable.class.getPackage().getName(),
                Pageable.class.getSimpleName()))
        .withProperties(Arrays.asList(
            property(Integer.class, "page"),
            property(Integer.class, "size"),
            property(String.class, "sort")))
        .build();
  }

  private AlternateTypePropertyBuilder property(Class<?> type, String name) {
    return new AlternateTypePropertyBuilder()
        .withName(name)
        .withType(type)
        .withCanRead(true)
        .withCanWrite(true);
  }
}
