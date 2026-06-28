package pe.nom.charlygastelo.app.notificationservice.application.usecase;

import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.domain.exception.NotificationNotFoundException;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class MarkNotificationAsReadUseCase {

    private final NotificationRepositoryPort repository;

    public Single<Notification> execute(String id) {
        log.info("Marking notification as read. id={}", id);

        return repository.findById(id)
                .switchIfEmpty(Single.error(
                        new NotificationNotFoundException("Notification not found: " + id)
                ))
                .map(Notification::markAsRead)
                .flatMap(repository::save)
                .doOnSuccess(notification ->
                        log.info("Notification marked as read. id={}", notification.id()))
                .doOnError(error ->
                        log.error("Error marking notification as read. id={}, reason={}",
                                id,
                                error.getMessage(),
                                error));
    }
}