package pe.nom.charlygastelo.app.notificationservice.application.usecase;

import io.reactivex.rxjava3.core.Maybe;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.domain.exception.NotificationNotFoundException;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class GetNotificationUseCase {

    private final NotificationRepositoryPort repository;

    public Maybe<Notification> byId(String id) {
        log.info("Searching notification by id={}", id);

        return repository.findById(id)
                .switchIfEmpty(Maybe.error(
                        new NotificationNotFoundException("Notification not found: " + id)
                ))
                .doOnSuccess(notification ->
                        log.info("Notification found. id={}, status={}",
                                notification.id(),
                                notification.status()))
                .doOnError(error ->
                        log.error("Error searching notification. id={}, reason={}",
                                id,
                                error.getMessage(),
                                error));
    }
}