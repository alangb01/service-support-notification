package pe.nom.charlygastelo.app.notificationservice.domain.exception;

public class NotificationBusinessException extends RuntimeException {

    public NotificationBusinessException(String message) {
        super(message);
    }
}