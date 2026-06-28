package pe.nom.charlygastelo.app.notificationservice.application.usecase;

import java.time.LocalDateTime;

import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.model.NotificationStatus;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationEventProducerPort;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationRepositoryPort;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationSenderPort;

@Slf4j
@RequiredArgsConstructor
public class CreateNotificationUseCase {

    private final NotificationRepositoryPort repository;
    private final NotificationSenderPort sender;
    private final NotificationEventProducerPort producer;

    public Single<Notification> execute(Notification notification) {
        log.info("Creating notification. customerId={}, type={}, channel={}",
                notification.customerId(),
                notification.type(),
                notification.channel());

        Notification pending = new Notification(
                notification.id(),
                notification.customerId(),
                notification.recipient(),
                notification.type(),
                notification.channel(),
                NotificationStatus.PENDING,
                notification.title(),
                notification.message(),
                notification.sourceEventId(),
                notification.sourceService(),
                LocalDateTime.now(),
                null,
                null
        );

        return repository.save(pending)
                .doOnSuccess(saved ->
                        log.info("Notification saved as PENDING. notificationId={}", saved.id()))
                .flatMap(saved ->
                        sender.send(saved)
                                .andThen(repository.save(saved.markAsSent()))
                                .flatMap(sent ->
                                        producer.publishNotificationSent(sent)
                                                .doOnComplete(() ->
                                                        log.info("NotificationSentEvent published. notificationId={}",
                                                                sent.id()))
                                                .andThen(Single.just(sent))
                                )
                                .onErrorResumeNext(error -> {
                                    log.error("Error sending notification. notificationId={}, reason={}",
                                            saved.id(),
                                            error.getMessage(),
                                            error);

                                    Notification failed = saved.markAsFailed();

                                    return repository.save(failed)
                                            .flatMap(failedSaved ->
                                                    producer.publishNotificationFailed(
                                                                    failedSaved,
                                                                    error.getMessage()
                                                            )
                                                            .andThen(Single.just(failedSaved))
                                            );
                                })
                )
                .doOnSuccess(saved ->
                        log.info("Notification process completed. notificationId={}, status={}",
                                saved.id(),
                                saved.status()))
                .doOnError(error ->
                        log.error("Notification process failed. customerId={}, reason={}",
                                notification.customerId(),
                                error.getMessage(),
                                error));
    }
}