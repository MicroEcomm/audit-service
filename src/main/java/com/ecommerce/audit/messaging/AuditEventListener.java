package com.ecommerce.audit.messaging;

import com.ecommerce.audit.entity.AuditLog;
import com.ecommerce.audit.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Asynchronously consumes ALL events from the audit.queue (#) binding.
 * Every domain event flowing through the system is persisted here for full observability.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditEventListener {

    private final AuditLogRepository auditLogRepository;

    @RabbitListener(queues = "audit.queue")
    public void handleAuditEvent(String payload) {
        log.info("Received audit event payload: {}", payload);
        try {
            // In production, deserialize payload to extract structured fields
            AuditLog log = AuditLog.builder()
                    .entityType("SYSTEM_EVENT")
                    .entityId("N/A")
                    .action("EVENT_RECEIVED")
                    .newValue(payload)
                    .createdAt(LocalDateTime.now())
                    .build();

            auditLogRepository.save(log);
        } catch (Exception ex) {
            log.error("Failed to persist audit event: {}", ex.getMessage());
        }
    }
}
