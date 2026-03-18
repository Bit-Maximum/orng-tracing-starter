package plugin.orng.tracing.config;

import lombok.*;
import org.springframework.boot.context.properties.*;

@Getter
@Setter
@ConfigurationProperties(prefix = "orng.tracing")
public class OrngTracingProperties {

    /**
     * Ссылка на OLPT Collector
     */
    private String oltpUrl;

    /**
     * Включает INFO лог при принятом запросе.
     * Пример: Incoming request: GET /employees?size=3
     */
    private boolean requestLogEnabled = true;

}

