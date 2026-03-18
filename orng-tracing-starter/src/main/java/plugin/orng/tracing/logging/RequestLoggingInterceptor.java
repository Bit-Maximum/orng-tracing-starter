package plugin.orng.tracing.logging;

import jakarta.servlet.http.*;
import lombok.extern.slf4j.*;
import org.springframework.web.servlet.*;

@Slf4j
public class RequestLoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
        HttpServletRequest request,
        HttpServletResponse response,
        Object handler
    ) {
        log.info("Incoming request: {} {}", request.getMethod(), buildPath(request));
        return true;
    }

    private String buildPath(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String query = request.getQueryString();
        return (query == null || query.isBlank()) ? uri : uri + "?" + query;
    }

}
