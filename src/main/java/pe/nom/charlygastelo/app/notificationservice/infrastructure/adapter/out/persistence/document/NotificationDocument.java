package pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence.document;

import java.time.LocalDateTime;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.nom.charlygastelo.app.notificationservice.domain.model.NotificationChannel;
import pe.nom.charlygastelo.app.notificationservice.domain.model.NotificationStatus;
import pe.nom.charlygastelo.app.notificationservice.domain.model.NotificationType;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "notifications")
public class NotificationDocument {

    @Id
    private String id;

    private String customerId;
    private String recipient;
    private NotificationType type;
    private NotificationChannel channel;
    private NotificationStatus status;
    private String title;
    private String message;
    private String sourceEventId;
    private String sourceService;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
    private LocalDateTime readAt;
}