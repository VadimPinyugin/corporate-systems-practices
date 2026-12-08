package ru.aks.library.messaging;

import jakarta.jms.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import ru.aks.library.audit.ChangeOperation;

@Component
public class NotificationMessageListener {
    private static final Logger LOG = LoggerFactory.getLogger(NotificationMessageListener.class);

    private final ChangeMessageReader messageReader;
    private final ObjectProvider<JavaMailSender> mailSender;
    private final boolean enabled;
    private final String[] recipients;
    private final String sender;

    public NotificationMessageListener(ChangeMessageReader messageReader, ObjectProvider<JavaMailSender> mailSender,
                                       @Value("${app.notifications.enabled:false}") boolean enabled,
                                       @Value("${app.notifications.recipients:}") String recipients,
                                       @Value("${app.notifications.from:${spring.mail.username:}}") String sender) {
        this.messageReader = messageReader;
        this.mailSender = mailSender;
        this.enabled = enabled;
        this.recipients = StringUtils.commaDelimitedListToStringArray(recipients);
        this.sender = sender;
    }

    @JmsListener(destination = "${app.jms.topic}", containerFactory = "topicListenerContainerFactory")
    public void notifyAboutDeletion(Message rawMessage) {
        ChangeMessage message;
        try {
            message = messageReader.read(rawMessage);
        } catch (IllegalArgumentException exception) {
            LOG.warn("JMS notification ignored an invalid message: {}", exception.getMessage());
            return;
        }

        // Выбранное условие: отправлять e-mail только при удалении книги.
        if (message.operation() != ChangeOperation.DELETE || !"BOOK".equals(message.entityType())) {
            return;
        }
        if (!enabled || recipients.length == 0 || !StringUtils.hasText(sender) || mailSender.getIfAvailable() == null) {
            LOG.info("Notification event: BOOK#{} was deleted; SMTP notification is disabled", message.entityId());
            return;
        }

        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom(sender);
        email.setTo(recipients);
        email.setSubject("Удалена книга из библиотечного каталога");
        email.setText("Удалена книга с id=" + message.entityId() + ".\nВремя: " + message.occurredAt()
                + ".\nДанные: " + message.details());
        mailSender.getObject().send(email);
        LOG.info("Email notification sent for deleted BOOK#{}", message.entityId());
    }
}
