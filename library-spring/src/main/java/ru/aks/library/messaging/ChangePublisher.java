package ru.aks.library.messaging;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import jakarta.jms.TextMessage;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import ru.aks.library.audit.EntityChangeEvent;

@Component
public class ChangePublisher {
    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;
    private final String topic;

    public ChangePublisher(@Qualifier("topicJmsTemplate") JmsTemplate jmsTemplate, ObjectMapper objectMapper,
                           @Value("${app.jms.topic}") String topic) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
        this.topic = topic;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publish(EntityChangeEvent event) {
        try {
            String body = objectMapper.writeValueAsString(ChangeMessage.from(event));
            jmsTemplate.send(topic, session -> {
                TextMessage message = session.createTextMessage(body);
                message.setStringProperty("schema", "library.change.v1");
                message.setStringProperty("entityType", event.entityType());
                message.setStringProperty("operation", event.operation().name());
                return message;
            });
        } catch (JacksonException exception) {
            throw new IllegalStateException("Не удалось сериализовать JMS-сообщение", exception);
        }
    }
}
