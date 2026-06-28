package pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence.document.NotificationDocument;
import reactor.core.publisher.Flux;

public interface NotificationReactiveRepository
        extends ReactiveMongoRepository<NotificationDocument, String> {

    Flux<NotificationDocument> findByCustomerId(String customerId);

    Flux<NotificationDocument> findByStatus(String status);
}