package pe.nom.charlygastelo.app.notificationservice.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import pe.nom.charlygastelo.app.notificationservice.application.usecase.CreateNotificationUseCase;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.DeleteNotificationUseCase;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.GetNotificationUseCase;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.ListNotificationsUseCase;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.MarkNotificationAsReadUseCase;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationEventProducerPort;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationRepositoryPort;
import pe.nom.charlygastelo.app.notificationservice.domain.port.NotificationSenderPort;

@Configuration
public class BeanConfig {

    @Bean
    public CreateNotificationUseCase createNotificationUseCase(
            NotificationRepositoryPort repository,
            NotificationSenderPort sender,
            NotificationEventProducerPort producer) {

        return new CreateNotificationUseCase(
                repository,
                sender,
                producer
        );
    }

    @Bean
    public GetNotificationUseCase getNotificationUseCase(
            NotificationRepositoryPort repository) {

        return new GetNotificationUseCase(repository);
    }

    @Bean
    public ListNotificationsUseCase listNotificationsUseCase(
            NotificationRepositoryPort repository) {

        return new ListNotificationsUseCase(repository);
    }

    @Bean
    public MarkNotificationAsReadUseCase markNotificationAsReadUseCase(
            NotificationRepositoryPort repository) {

        return new MarkNotificationAsReadUseCase(repository);
    }

    @Bean
    public DeleteNotificationUseCase deleteNotificationUseCase(
            NotificationRepositoryPort repository) {

        return new DeleteNotificationUseCase(repository);
    }
}