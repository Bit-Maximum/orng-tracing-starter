# orng-tracing-starter

### Spring Boot starter для подключения трасировки

Стартер автоматически:

* включает Micrometer Tracing + OpenTelemetry;
* поддерживает W3C trace propagation (заголовок: "traceparent");
* добавляет traceId и spanId в логи;
* логирует входящие HTTP-запросы.

Пример заголовка:

```
traceparent: 00-f31a8a3e27cb41f89478e0ccb28f1c24-c606f5d960f929a1-01
```

## 2. Использование в других сервисах

1. Подключить starter

```xml

<dependency>
    <groupId>plugin.orng</groupId>
    <artifactId>orng-tracing-starter</artifactId>
</dependency>
```

2. В `application.properties` указать ссылку на OLTP Collector

```properties
#
# Обязательно
#
orng.tracing.oltp-url=${OLTP_URL:http://localhost:4317}
#
# Опционально
#
orng.tracing.request-log-enabled=true
management.tracing.sampling.probability=${OLTP_TRACING_PROBABILITY:0.1}
```

### Trace в логах

Стартер автоматически добавляет в логи:

* traceId
* spanId

Пример:

```
2026-03-12T16:39:32.556+10:00  INFO 23224 --- [nio-8081-exec-3] [f31a8a3e27cb41f89478e0ccb28f1c24::7c4ed9be77e306cf] p.o.t.logging.RequestLoggingInterceptor  : Incoming request: POST /offices/1/employees
```
