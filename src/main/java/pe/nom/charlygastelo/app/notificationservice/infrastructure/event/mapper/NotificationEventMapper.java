package pe.nom.charlygastelo.app.notificationservice.infrastructure.event.mapper;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.domain.model.NotificationChannel;
import pe.nom.charlygastelo.app.notificationservice.domain.model.NotificationStatus;
import pe.nom.charlygastelo.app.notificationservice.domain.model.NotificationType;
import pe.nom.charlygastelo.app.shared.avro.dto.AccountCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.AccountUpdatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CardBlockedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CardCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CardDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CreditChargedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CreditCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CreditOverdueEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CreditPaidEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CreditUpdatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.MovementCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.NotificationFailedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.NotificationSentEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCompletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionFailedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletUpdatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletLinkedDebitCardEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletUnlinkedDebitCardEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.YankiPaymentCompletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.YankiPaymentFailedEvent;

@Component
public class NotificationEventMapper {

    public Notification fromAccountCreated(AccountCreatedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.ACCOUNT_CREATED,
                "Account created",
                "Your bank account was created successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromAccountUpdated(AccountUpdatedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.ACCOUNT_UPDATED,
                "Account updated",
                "Your bank account was updated successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCardCreated(CardCreatedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.CARD_CREATED,
                "Card created",
                "Your card was created successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCardBlocked(CardBlockedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.CARD_BLOCKED,
                "Card blocked",
                "Your card has been blocked.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCardDeleted(CardDeletedEvent event) {
        return build(
                "",
                NotificationType.CARD_DELETED,
                "Card deleted",
                "A card was deleted from your profile.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCreditCreated(CreditCreatedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.CREDIT_CREATED,
                "Credit created",
                "Your credit product was created successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCreditUpdated(CreditUpdatedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.CREDIT_UPDATED,
                "Credit updated",
                "Your credit product was updated successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCreditPaid(CreditPaidEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.CREDIT_PAID,
                "Credit payment received",
                "Your credit payment was processed successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCreditCharged(CreditChargedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.CREDIT_CHARGED,
                "Credit card charge",
                "A charge was applied to your credit card.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromCreditOverdue(CreditOverdueEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.CREDIT_OVERDUE,
                "Overdue credit",
                "You have an overdue credit product.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromTransactionCreated(TransactionCreatedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.TRANSACTION_CREATED,
                "Transaction created",
                "Your transaction was registered and is being processed.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromTransactionCompleted(TransactionCompletedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.TRANSACTION_COMPLETED,
                "Transaction completed",
                "Your transaction was completed successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromTransactionFailed(TransactionFailedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.TRANSACTION_FAILED,
                "Transaction failed",
                event.getReason().toString(),
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromMovementCreated(MovementCreatedEvent event) {
        return build(
                event.getCustomerId().toString(),
                NotificationType.MOVEMENT_CREATED,
                "Movement registered",
                "A movement was registered in your product.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public NotificationSentEvent toNotificationSentEvent(Notification notification) {
        return NotificationSentEvent.newBuilder()
                .setEventId(UUID.randomUUID().toString())
                .setEventType("NOTIFICATION_SENT")
                .setOccurredAt(Instant.now().toString())
                .setVersion("1.0")
                .setSource("notification-service")
                .setNotificationId(notification.id())
                .setCustomerId(notification.customerId())
                .setChannel(notification.channel().name())
                .setType(notification.type().name())
                .setRecipient(notification.recipient())
                .setStatus(notification.status().name())
                .build();
    }

    public NotificationFailedEvent toNotificationFailedEvent(
            Notification notification,
            String reason) {

        return NotificationFailedEvent.newBuilder()
                .setEventId(UUID.randomUUID().toString())
                .setEventType("NOTIFICATION_FAILED")
                .setOccurredAt(Instant.now().toString())
                .setVersion("1.0")
                .setSource("notification-service")
                .setNotificationId(notification.id())
                .setCustomerId(notification.customerId())
                .setReason(reason == null ? "" : reason)
                .build();
    }

    private Notification build(
            String customerId,
            NotificationType type,
            String title,
            String message,
            String sourceEventId,
            String sourceService) {

        return new Notification(
                null,
                customerId,
                customerId,
                type,
                NotificationChannel.PUSH,
                NotificationStatus.PENDING,
                title,
                message,
                sourceEventId,
                sourceService,
                LocalDateTime.now(),
                null,
                null
        );
    }

    public Notification fromWalletCreated(WalletCreatedEvent event) {
        return build(
                event.getDocumentNumber().toString(),
                NotificationType.WALLET_CREATED,
                "Yanki wallet created",
                "Your Yanki wallet was created successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromWalletUpdated(WalletUpdatedEvent event) {
        return build(
                event.getPhone().toString(),
                NotificationType.WALLET_UPDATED,
                "Yanki wallet updated",
                "Your Yanki wallet information was updated.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromWalletDeleted(WalletDeletedEvent event) {
        return build(
                event.getPhone().toString(),
                NotificationType.WALLET_DELETED,
                "Yanki wallet deleted",
                "Your Yanki wallet was deleted.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromWalletLinkedDebitCard(WalletLinkedDebitCardEvent event) {
        return build(
                event.getPhone().toString(),
                NotificationType.WALLET_LINKED_DEBIT_CARD,
                "Debit card linked",
                "Your debit card has been linked to your Yanki wallet.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromWalletUnlinkedDebitCard(WalletUnlinkedDebitCardEvent event) {
        return build(
                event.getPhone().toString(),
                NotificationType.WALLET_UNLINKED_DEBIT_CARD,
                "Debit card unlinked",
                "Your debit card has been removed from your Yanki wallet.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromYankiPaymentCompleted(YankiPaymentCompletedEvent event) {
        return build(
                event.getSourcePhone().toString(),
                NotificationType.YANKI_PAYMENT_COMPLETED,
                "Yanki payment completed",
                "Your Yanki payment was completed successfully.",
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }

    public Notification fromYankiPaymentFailed(YankiPaymentFailedEvent event) {
        return build(
                event.getSourcePhone().toString(),
                NotificationType.YANKI_PAYMENT_FAILED,
                "Yanki payment failed",
                event.getReason().toString(),
                event.getEventId().toString(),
                event.getSource().toString()
        );
    }
}