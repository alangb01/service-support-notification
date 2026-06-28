package pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence;


import org.springframework.stereotype.Repository;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationRepositoryPort;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence.mapper.NotificationPersistenceMapper;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.out.persistence.repository.NotificationReactiveRepository;
import reactor.adapter.rxjava.RxJava3Adapter;

@Repository
@RequiredArgsConstructor
public class NotificationRepositoryAdapter implements NotificationRepositoryPort {

    private final NotificationReactiveRepository repository;
    private final NotificationPersistenceMapper mapper;

    @Override
    public Single<Notification> save(Notification notification) {
        return RxJava3Adapter.monoToSingle(
                repository.save(mapper.toDocument(notification))
        ).map(mapper::toDomain);
    }

    @Override
    public Maybe<Notification> findById(String id) {
        return RxJava3Adapter.monoToMaybe(repository.findById(id))
                .map(mapper::toDomain);
    }

    @Override
    public Flowable<Notification> findAll() {
        return RxJava3Adapter.fluxToFlowable(repository.findAll())
                .map(mapper::toDomain);
    }

    @Override
    public Flowable<Notification> findByCustomerId(String customerId) {
        return RxJava3Adapter.fluxToFlowable(repository.findByCustomerId(customerId))
                .map(mapper::toDomain);
    }

    @Override
    public Flowable<Notification> findByStatus(String status) {
        return RxJava3Adapter.fluxToFlowable(repository.findByStatus(status))
                .map(mapper::toDomain);
    }

    @Override
    public Completable deleteById(String id) {
        return RxJava3Adapter.monoToCompletable(repository.deleteById(id));
    }
}