package pe.nom.charlygastelo.app.notificationservice.domain.port;

import io.reactivex.rxjava3.core.Completable;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;

public interface NotificationSenderPort {

    Completable send(Notification notification);
}