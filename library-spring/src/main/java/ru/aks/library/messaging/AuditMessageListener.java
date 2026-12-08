package ru.aks.library.messaging;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import jakarta.jms.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.aks.library.audit.ChangeLog;
import ru.aks.library.audit.ChangeLogRepository;
import ru.aks.library.audit.EntityChangeEvent;

@Component
public class AuditMessageListener {
    private static final Logger LOG = LoggerFactory.getLogger(AuditMessageListener.class);

    private final ChangeMessageReader messageReader;
    private final ChangeLogRepository changeLogRepository;
    private final ObjectMapper objectMapper;

    public AuditMessageListener(ChangeMessageReader messageReader, ChangeLogRepository changeLogRepository,
                                ObjectMapper objectMapper) {
        this.messageReader = messageReader;
        this.changeLogRepository = changeLogRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    @JmsListener(destination = "${app.jms.topic}", containerFactory = "topicListenerContainerFactory")
    public void audit(Message rawMessage) {
        try {
            ChangeMessage message = messageReader.read(rawMessage);
            EntityChangeEvent event = new EntityChangeEvent(message.operation(), message.entityType(),
                    message.entityId(), message.occurredAt(), message.details());
            changeLogRepository.save(ChangeLog.from(event, objectMapper.writeValueAsString(message.details())));
            LOG.info("JMS audit: {} {}#{}", message.operation(), message.entityType(), message.entityId());
        } catch (IllegalArgumentException | JacksonException exception) {
            LOG.warn("JMS audit ignored an invalid message: {}", exception.getMessage());
        }
    }
}
