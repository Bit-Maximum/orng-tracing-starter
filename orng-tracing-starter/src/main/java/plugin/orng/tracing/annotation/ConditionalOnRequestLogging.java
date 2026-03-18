package plugin.orng.tracing.annotation;

import java.lang.annotation.*;

import org.springframework.boot.autoconfigure.condition.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
@ConditionalOnProperty(
    prefix = "orng.tracing",
    name = "request-log-enabled",
    havingValue = "true",
    matchIfMissing = true
)
public @interface ConditionalOnRequestLogging {

}
