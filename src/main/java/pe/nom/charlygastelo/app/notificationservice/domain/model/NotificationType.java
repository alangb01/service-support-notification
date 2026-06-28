package pe.nom.charlygastelo.app.notificationservice.domain.model;

public enum NotificationType {

    ACCOUNT_CREATED,
    ACCOUNT_UPDATED,

    CARD_CREATED,
    CARD_BLOCKED,
    CARD_DELETED,

    CREDIT_CREATED,
    CREDIT_UPDATED,
    CREDIT_PAID,
    CREDIT_CHARGED,
    CREDIT_OVERDUE,

    TRANSACTION_CREATED,
    TRANSACTION_COMPLETED,
    TRANSACTION_FAILED,

    MOVEMENT_CREATED
}