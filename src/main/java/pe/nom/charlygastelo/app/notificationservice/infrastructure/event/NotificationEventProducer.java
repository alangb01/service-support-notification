package pe.nom.charlygastelo.app.notificationservice.infrastructure.event;


import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import io.reactivex.rxjava3.core.Completable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationEventProducerPort;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.event.mapper.NotificationEventMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationEventProducer implements NotificationEventProducerPort {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final AvroJsonSerializer avroJsonSerializer;
    private final NotificationEventMapper mapper;

    @Value("${topic.notification-sent}")
    private String notificationSentTopic;

    @Value("${topic.notification-failed}")
    private String notificationFailedTopic;

    @Override
    public Completable publishNotificationSent(Notification notification) {
        return publish(
                notificationSentTopic,
                notification.id(),
                mapper.toNotificationSentEvent(notification)
        );
    }

    @Override
    public Completable publishNotificationFailed(
            Notification notification,
            String reason) {

        return publish(
                notificationFailedTopic,
                notification.id(),
                mapper.toNotificationFailedEvent(notification, reason)
        );
    }

    private Completable publish(
            String topic,
            String key,
            SpecificRecordBase event) {

        return Completable.create(emitter -> {
            try {
                String payload = avroJsonSerializer.serialize(event);

                kafkaTemplate.send(topic, key, payload)
                        .whenComplete((result, error) -> {
                            if (error != null) {
                                log.error(
                                        "Error publishing notification event. topic={}, key={}, reason={}",
                                        topic,
                                        key,
                                        error.getMessage(),
                                        error
                                );
                                emitter.onError(error);
                                return;
                            }

                            log.info(
                                    "Notification event published successfully. topic={}, key={}",
                                    topic,
                                    key
                            );
                            emitter.onComplete();
                        });

            }
            catch (Exception e) {
                emitter.onError(e);
            }
        });
    }
}