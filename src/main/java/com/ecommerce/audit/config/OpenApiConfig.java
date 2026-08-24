package com.ecommerce.audit.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Audit Service API",
                version = "1.0",
                description = "Captures all system events for full auditability. Consumes from audit.queue and persists to partitioned audit_logs table.",
                contact = @Contact(name = "MicroEcomm", email = "support@microecomm.io")
        )
)
public class OpenApiConfig {
}
