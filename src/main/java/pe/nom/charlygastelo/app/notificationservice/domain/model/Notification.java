package pe.nom.charlygastelo.app.notificationservice.domain.model;

import java.time.LocalDateTime;

public record Notification(
        String id,
        String customerId,
        String recipient,
        NotificationType type,
        NotificationChannel channel,
        NotificationStatus status,
        String title,
        String message,
        String sourceEventId,
        String sourceService,
        LocalDateTime createdAt,
        LocalDateTime sentAt,
        LocalDateTime readAt
) {

    public Notification markAsSent() {
        return new Notification(
                id,
                customerId,
                recipient,
                type,
                channel,
                NotificationStatus.SENT,
                title,
                message,
                sourceEventId,
                sourceService,
                createdAt,
                LocalDateTime.now(),
                readAt
        );
    }

    public Notification markAsFailed() {
        return new Notification(
                id,
                customerId,
                recipient,
                type,
                channel,
                NotificationStatus.FAILED,
                title,
                message,
                sourceEventId,
                sourceService,
                createdAt,
                sentAt,
                readAt
        );
    }

    public Notification markAsRead() {
        return new Notification(
                id,
                customerId,
                recipient,
                type,
                channel,
                NotificationStatus.READ,
                title,
                message,
                sourceEventId,
                sourceService,
                createdAt,
                sentAt,
                LocalDateTime.now()
        );
    }
}