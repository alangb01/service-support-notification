package pe.nom.charlygastelo.app.notificationservice.application.usecase;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.domain.exception.NotificationNotFoundException;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class DeleteNotificationUseCase {

    private final NotificationRepositoryPort repository;

    public Completable execute(String id) {
        log.info("Deleting notification. id={}", id);

        return repository.findById(id)
                .switchIfEmpty(Single.error(
                        new NotificationNotFoundException("Notification not found: " + id)
                ))
                .flatMapCompletable(notification ->
                        repository.deleteById(id)
                )
                .doOnComplete(() ->
                        log.info("Notification deleted. id={}", id))
                .doOnError(error ->
                        log.error("Error deleting notification. id={}, reason={}",
                                id,
                                error.getMessage(),
                                error));
    }
}