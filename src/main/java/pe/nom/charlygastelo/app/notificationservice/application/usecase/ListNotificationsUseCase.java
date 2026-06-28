package pe.nom.charlygastelo.app.notificationservice.application.usecase;

import io.reactivex.rxjava3.core.Flowable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class ListNotificationsUseCase {

    private final NotificationRepositoryPort repository;

    public Flowable<Notification> all() {
        log.info("Listing notifications");

        return repository.findAll()
                .doOnComplete(() ->
                        log.info("Notifications listed successfully"))
                .doOnError(error ->
                        log.error("Error listing notifications: {}",
                                error.getMessage(),
                                error));
    }

    public Flowable<Notification> byCustomer(String customerId) {
        log.info("Listing notifications by customerId={}", customerId);

        return repository.findByCustomerId(customerId)
                .doOnComplete(() ->
                        log.info("Customer notifications listed. customerId={}", customerId))
                .doOnError(error ->
                        log.error("Error listing customer notifications. customerId={}, reason={}",
                                customerId,
                                error.getMessage(),
                                error));
    }

    public Flowable<Notification> byStatus(String status) {
        log.info("Listing notifications by status={}", status);

        return repository.findByStatus(status)
                .doOnComplete(() ->
                        log.info("Notifications listed by status={}", status))
                .doOnError(error ->
                        log.error("Error listing notifications by status={}, reason={}",
                                status,
                                error.getMessage(),
                                error));
    }
}