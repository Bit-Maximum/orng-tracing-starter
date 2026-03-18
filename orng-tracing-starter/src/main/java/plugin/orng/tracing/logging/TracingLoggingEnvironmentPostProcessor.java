package plugin.orng.tracing.logging;

import java.util.*;

import org.springframework.boot.*;
import org.springframework.boot.env.*;
import org.springframework.core.annotation.*;
import org.springframework.core.env.*;

@Order
public class TracingLoggingEnvironmentPostProcessor implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(
        ConfigurableEnvironment environment,
        SpringApplication application
    ) {
        Map<String, Object> propertySource = new LinkedHashMap<>();

        propertySource.put(
            "logging.pattern.correlation",
            "[%X{traceId:-}::%X{spanId:-}] "
        );

        propertySource.put(
            "logging.include-application-name",
            "false"
        );

        propertySource.put(
            "spring.cloud.openfeign.micrometer.enabled",
            "true"
        );

        environment.getPropertySources().addLast(
            new MapPropertySource("override", propertySource)
        );
    }

}
