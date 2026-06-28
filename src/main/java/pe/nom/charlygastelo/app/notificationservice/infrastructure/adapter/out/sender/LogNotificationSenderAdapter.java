package pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.sender;

import org.springframework.stereotype.Component;

import io.reactivex.rxjava3.core.Completable;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationSenderPort;

@Slf4j
@Component
public class LogNotificationSenderAdapter implements NotificationSenderPort {

    @Override
    public Completable send(Notification notification) {
        return Completable.fromRunnable(() ->
                log.info(
                        "Notification sent by simulated sender. notificationId={}, customerId={}, channel={}, recipient={}, type={}",
                        notification.id(),
                        notification.customerId(),
                        notification.channel(),
                        notification.recipient(),
                        notification.type()
                )
        );
    }
}