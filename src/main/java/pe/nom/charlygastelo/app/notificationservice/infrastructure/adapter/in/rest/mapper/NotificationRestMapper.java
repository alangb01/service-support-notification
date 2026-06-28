package pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;

import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.in.rest.response.NotificationResponse;

@Component
public class NotificationRestMapper {

    public NotificationResponse toResponse(Notification notification) {
        return new NotificationResponse(
                notification.id(),
                notification.customerId(),
                notification.recipient(),
                notification.type().name(),
                notification.channel().name(),
                notification.status().name(),
                notification.title(),
                notification.message(),
                notification.sourceEventId(),
                notification.sourceService(),
                notification.createdAt(),
                notification.sentAt(),
                notification.readAt()
        );
    }
}