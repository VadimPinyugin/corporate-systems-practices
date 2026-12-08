package ru.aks.library.messaging;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.TextMessage;
import org.springframework.stereotype.Component;

@Component
public class ChangeMessageReader {
    private final ObjectMapper objectMapper;

    public ChangeMessageReader(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public ChangeMessage read(Message message) {
        try {
            if (!(message instanceof TextMessage textMessage)
                    || !"library.change.v1".equals(message.getStringProperty("schema"))) {
                throw new IllegalArgumentException("Получено сообщение неподдерживаемого типа или схемы");
            }
            ChangeMessage payload = objectMapper.readValue(textMessage.getText(), ChangeMessage.class);
            payload.validate();
            return payload;
        } catch (JMSException | JacksonException exception) {
            throw new IllegalArgumentException("Не удалось прочитать JMS-сообщение", exception);
        }
    }
}
