package pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;

import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence.document.NotificationDocument;

@Component
public class NotificationPersistenceMapper {

    public NotificationDocument toDocument(Notification notification) {
        return NotificationDocument.builder()
                .id(notification.id())
                .customerId(notification.customerId())
                .recipient(notification.recipient())
                .type(notification.type())
                .channel(notification.channel())
                .status(notification.status())
                .title(notification.title())
                .message(notification.message())
                .sourceEventId(notification.sourceEventId())
                .sourceService(notification.sourceService())
                .createdAt(notification.createdAt())
                .sentAt(notification.sentAt())
                .readAt(notification.readAt())
                .build();
    }

    public Notification toDomain(NotificationDocument document) {
        return new Notification(
                document.getId(),
                document.getCustomerId(),
                document.getRecipient(),
                document.getType(),
                document.getChannel(),
                document.getStatus(),
                document.getTitle(),
                document.getMessage(),
                document.getSourceEventId(),
                document.getSourceService(),
                document.getCreatedAt(),
                document.getSentAt(),
                document.getReadAt()
        );
    }
}