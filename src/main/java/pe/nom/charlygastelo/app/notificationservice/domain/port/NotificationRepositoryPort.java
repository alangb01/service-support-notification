package pe.nom.charlygastelo.app.notificationservice.domain.port;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;

public interface NotificationRepositoryPort {

    Single<Notification> save(Notification notification);

    Maybe<Notification> findById(String id);

    Flowable<Notification> findAll();

    Flowable<Notification> findByCustomerId(String customerId);

    Flowable<Notification> findByStatus(String status);

    Completable deleteById(String id);
}