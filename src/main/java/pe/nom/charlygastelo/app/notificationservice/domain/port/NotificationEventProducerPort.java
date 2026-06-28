package pe.nom.charlygastelo.app.notificationservice.domain.port;

import io.reactivex.rxjava3.core.Completable;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;

public interface NotificationEventProducerPort {

    Completable publishNotificationSent(Notification notification);

    Completable publishNotificationFailed(Notification notification, String reason);
}