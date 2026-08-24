package com.ecommerce.audit.controller;

import com.ecommerce.audit.entity.AuditLog;
import com.ecommerce.audit.repository.AuditLogRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API for querying audit logs.
 * Audit logs are primarily created via RabbitMQ events,
 * but this controller exposes query capabilities.
 */
@RestController
@RequestMapping("/api/v1/audit")
@RequiredArgsConstructor
@Tag(name = "Audit Logs", description = "Query system audit trail")
public class AuditController {

    private final AuditLogRepository auditLogRepository;

    @GetMapping
    @Operation(summary = "Get all audit logs (paginated)")
    public ResponseEntity<Page<AuditLog>> getAllLogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(
                auditLogRepository.findAll(PageRequest.of(page, size, Sort.by("id").descending()))
        );
    }

    @GetMapping("/entity/{type}/{id}")
    @Operation(summary = "Get audit logs for a specific entity")
    public ResponseEntity<List<AuditLog>> getByEntity(
            @PathVariable String type,
            @PathVariable String id) {
        return ResponseEntity.ok(auditLogRepository.findByEntityTypeAndEntityId(type, id));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get audit logs performed by a specific user")
    public ResponseEntity<List<AuditLog>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(auditLogRepository.findByPerformedBy(userId));
    }

    @GetMapping("/health")
    @Operation(summary = "Service health check")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Audit Service is running!");
    }
}
