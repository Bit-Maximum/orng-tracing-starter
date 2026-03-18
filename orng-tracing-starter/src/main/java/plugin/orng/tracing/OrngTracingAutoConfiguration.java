package plugin.orng.tracing;

import jakarta.annotation.*;
import lombok.extern.slf4j.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.boot.autoconfigure.condition.*;
import org.springframework.boot.autoconfigure.web.servlet.*;
import org.springframework.boot.context.properties.*;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.*;

import plugin.orng.tracing.config.*;
import plugin.orng.tracing.logging.*;

@Slf4j
@Configuration
@Import(OrngOltpConfig.class)
@AutoConfigureAfter(WebMvcAutoConfiguration.class)
@EnableConfigurationProperties(OrngTracingProperties.class)
public class OrngTracingAutoConfiguration {

    @PostConstruct
    public void init() {
        log.info("orng-tracing-starter initialised!");
    }

    @Bean
    @ConditionalOnProperty(
        prefix = "orng.tracing",
        name = "request-log-enabled",
        havingValue = "true",
        matchIfMissing = true
    )
    public RequestLoggingInterceptor requestLoggingInterceptor() {
        return new RequestLoggingInterceptor();
    }

    @Bean
    @ConditionalOnProperty(
        prefix = "orng.tracing",
        name = "request-log-enabled",
        havingValue = "true",
        matchIfMissing = true
    )
    public WebMvcConfigurer requestLoggingWebMvcConfigurer(RequestLoggingInterceptor interceptor) {

        return new WebMvcConfigurer() {
            @Override
            public void addInterceptors(InterceptorRegistry registry) {
                registry.addInterceptor(interceptor)
                    .addPathPatterns("/**")
                    .excludePathPatterns(
                        "/actuator**",
                        "/swagger**",
                        "/v3/api-docs"
                    );
            }
        };
    }

}
