package plugin.orng.tracing.config;

import io.opentelemetry.exporter.otlp.trace.*;
import lombok.*;
import org.springframework.context.annotation.*;

@Configuration
@RequiredArgsConstructor
public class OrngOltpConfig {

    private final OrngTracingProperties orngTracingProperties;

    @Bean
    public OtlpGrpcSpanExporter exporter() {
        return OtlpGrpcSpanExporter.builder()
            .setEndpoint(orngTracingProperties.getOltpUrl())
            .build();
    }

}

