package ru.aks.library.messaging;

import ru.aks.library.audit.ChangeOperation;
import ru.aks.library.audit.EntityChangeEvent;

import java.time.Instant;
import java.util.Map;

public record ChangeMessage(String schema, ChangeOperation operation, String entityType, Long entityId,
                            Instant occurredAt, Map<String, Object> details) {
    public static ChangeMessage from(EntityChangeEvent event) {
        return new ChangeMessage("library.change.v1", event.operation(), event.entityType(), event.entityId(),
                event.occurredAt(), event.details());
    }

    public void validate() {
        if (!"library.change.v1".equals(schema) || operation == null || entityType == null || entityType.isBlank()
                || entityId == null || entityId < 1 || occurredAt == null || details == null) {
            throw new IllegalArgumentException("Сообщение JMS не соответствует схеме library.change.v1");
        }
    }
}
