package pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.in.rest;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.DeleteNotificationUseCase;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.GetNotificationUseCase;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.ListNotificationsUseCase;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.MarkNotificationAsReadUseCase;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.in.rest.mapper.NotificationRestMapper;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.adapter.in.rest.response.NotificationResponse;

@RestController
@RequestMapping("/api/notifications")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
public class NotificationController {

    private final GetNotificationUseCase getUseCase;
    private final ListNotificationsUseCase listUseCase;
    private final MarkNotificationAsReadUseCase markAsReadUseCase;
    private final DeleteNotificationUseCase deleteUseCase;
    private final NotificationRestMapper mapper;

    @GetMapping("/{id}")
    public Single<NotificationResponse> findById(@PathVariable String id) {
        return getUseCase.byId(id)
                .map(mapper::toResponse)
                .toSingle();
    }

    @GetMapping
    public Flowable<NotificationResponse> findAll() {
        return listUseCase.all()
                .map(mapper::toResponse);
    }

    @GetMapping("/customer/{customerId}")
    public Flowable<NotificationResponse> findByCustomer(
            @PathVariable String customerId) {

        return listUseCase.byCustomer(customerId)
                .map(mapper::toResponse);
    }

    @GetMapping("/status/{status}")
    public Flowable<NotificationResponse> findByStatus(
            @PathVariable String status) {

        return listUseCase.byStatus(status)
                .map(mapper::toResponse);
    }

    @PatchMapping("/{id}/read")
    public Single<NotificationResponse> markAsRead(@PathVariable String id) {
        return markAsReadUseCase.execute(id)
                .map(mapper::toResponse);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Completable delete(@PathVariable String id) {
        return deleteUseCase.execute(id);
    }
}