package pe.nom.charlygastelo.app.notificationservice.infrastructure.event;

import org.apache.avro.Schema;
import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.notificationservice.application.usecase.CreateNotificationUseCase;
import pe.nom.charlygastelo.app.notificationservice.domain.model.Notification;
import pe.nom.charlygastelo.app.notificationservice.infrastructure.event.mapper.NotificationEventMapper;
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
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCompletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionFailedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletLinkedDebitCardEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletUpdatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.WalletUnlinkedDebitCardEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.YankiPaymentCompletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.YankiPaymentFailedEvent;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationEventConsumer {

    private final AvroJsonDeserializer deserializer;
    private final NotificationEventMapper mapper;
    private final CreateNotificationUseCase createNotificationUseCase;

    @KafkaListener(topics = "${topic.account-created}", groupId = "notification-service")
    public void consumeAccountCreated(String message) {
        consume(
                message,
                AccountCreatedEvent.class,
                AccountCreatedEvent.getClassSchema(),
                mapper::fromAccountCreated
        );
    }

    @KafkaListener(topics = "${topic.account-updated}", groupId = "notification-service")
    public void consumeAccountUpdated(String message) {
        consume(
                message,
                AccountUpdatedEvent.class,
                AccountUpdatedEvent.getClassSchema(),
                mapper::fromAccountUpdated
        );
    }

    @KafkaListener(topics = "${topic.card-created}", groupId = "notification-service")
    public void consumeCardCreated(String message) {
        consume(
                message,
                CardCreatedEvent.class,
                CardCreatedEvent.getClassSchema(),
                mapper::fromCardCreated
        );
    }

    @KafkaListener(topics = "${topic.card-blocked}", groupId = "notification-service")
    public void consumeCardBlocked(String message) {
        consume(
                message,
                CardBlockedEvent.class,
                CardBlockedEvent.getClassSchema(),
                mapper::fromCardBlocked
        );
    }

    @KafkaListener(topics = "${topic.card-deleted}", groupId = "notification-service")
    public void consumeCardDeleted(String message) {
        consume(
                message,
                CardDeletedEvent.class,
                CardDeletedEvent.getClassSchema(),
                mapper::fromCardDeleted
        );
    }

    @KafkaListener(topics = "${topic.credit-created}", groupId = "notification-service")
    public void consumeCreditCreated(String message) {
        consume(
                message,
                CreditCreatedEvent.class,
                CreditCreatedEvent.getClassSchema(),
                mapper::fromCreditCreated
        );
    }

    @KafkaListener(topics = "${topic.credit-updated}", groupId = "notification-service")
    public void consumeCreditUpdated(String message) {
        consume(
                message,
                CreditUpdatedEvent.class,
                CreditUpdatedEvent.getClassSchema(),
                mapper::fromCreditUpdated
        );
    }

    @KafkaListener(topics = "${topic.credit-paid}", groupId = "notification-service")
    public void consumeCreditPaid(String message) {
        consume(
                message,
                CreditPaidEvent.class,
                CreditPaidEvent.getClassSchema(),
                mapper::fromCreditPaid
        );
    }

    @KafkaListener(topics = "${topic.credit-charged}", groupId = "notification-service")
    public void consumeCreditCharged(String message) {
        consume(
                message,
                CreditChargedEvent.class,
                CreditChargedEvent.getClassSchema(),
                mapper::fromCreditCharged
        );
    }

    @KafkaListener(topics = "${topic.credit-overdue}", groupId = "notification-service")
    public void consumeCreditOverdue(String message) {
        consume(
                message,
                CreditOverdueEvent.class,
                CreditOverdueEvent.getClassSchema(),
                mapper::fromCreditOverdue
        );
    }

    @KafkaListener(topics = "${topic.transaction-created}", groupId = "notification-service")
    public void consumeTransactionCreated(String message) {
        consume(
                message,
                TransactionCreatedEvent.class,
                TransactionCreatedEvent.getClassSchema(),
                mapper::fromTransactionCreated
        );
    }

    @KafkaListener(topics = "${topic.transaction-completed}", groupId = "notification-service")
    public void consumeTransactionCompleted(String message) {
        consume(
                message,
                TransactionCompletedEvent.class,
                TransactionCompletedEvent.getClassSchema(),
                mapper::fromTransactionCompleted
        );
    }

    @KafkaListener(topics = "${topic.transaction-failed}", groupId = "notification-service")
    public void consumeTransactionFailed(String message) {
        consume(
                message,
                TransactionFailedEvent.class,
                TransactionFailedEvent.getClassSchema(),
                mapper::fromTransactionFailed
        );
    }

    @KafkaListener(topics = "${topic.movement-created}", groupId = "notification-service")
    public void consumeMovementCreated(String message) {
        consume(
                message,
                MovementCreatedEvent.class,
                MovementCreatedEvent.getClassSchema(),
                mapper::fromMovementCreated
        );
    }

    @KafkaListener(topics = "${topic.wallet-created}", groupId = "notification-service")
    public void consumeWalletCreated(String message) {
        consume(
                message,
                WalletCreatedEvent.class,
                WalletCreatedEvent.getClassSchema(),
                mapper::fromWalletCreated
        );
    }

    @KafkaListener(topics = "${topic.wallet-updated}", groupId = "notification-service")
    public void consumeWalletUpdated(String message) {
        consume(
                message,
                WalletUpdatedEvent.class,
                WalletUpdatedEvent.getClassSchema(),
                mapper::fromWalletUpdated
        );
    }

    @KafkaListener(topics = "${topic.wallet-deleted}", groupId = "notification-service")
    public void consumeWalletDeleted(String message) {
        consume(
                message,
                WalletDeletedEvent.class,
                WalletDeletedEvent.getClassSchema(),
                mapper::fromWalletDeleted
        );
    }

    @KafkaListener(topics = "${topic.wallet-linked-debit-card}", groupId = "notification-service")
    public void consumeWalletLinkedDebitCard(String message) {
        consume(
                message,
                WalletLinkedDebitCardEvent.class,
                WalletLinkedDebitCardEvent.getClassSchema(),
                mapper::fromWalletLinkedDebitCard
        );
    }

    @KafkaListener(topics = "${topic.wallet-unlinked-debit-card}", groupId = "notification-service")
    public void consumeWalletUnlinkedDebitCard(String message) {
        consume(
                message,
                WalletUnlinkedDebitCardEvent.class,
                WalletUnlinkedDebitCardEvent.getClassSchema(),
                mapper::fromWalletUnlinkedDebitCard
        );
    }

    @KafkaListener(topics = "${topic.yanki-payment-completed}", groupId = "notification-service")
    public void consumeYankiPaymentCompleted(String message) {
        consume(
                message,
                YankiPaymentCompletedEvent.class,
                YankiPaymentCompletedEvent.getClassSchema(),
                mapper::fromYankiPaymentCompleted
        );
    }

    @KafkaListener(topics = "${topic.yanki-payment-failed}", groupId = "notification-service")
    public void consumeYankiPaymentFailed(String message) {
        consume(
                message,
                YankiPaymentFailedEvent.class,
                YankiPaymentFailedEvent.getClassSchema(),
                mapper::fromYankiPaymentFailed
        );
    }

    private <T extends SpecificRecordBase> void consume(
            String message,
            Class<T> eventClass,
            Schema schema,
            java.util.function.Function<T, Notification> mapperFunction) {

        String eventName = eventClass.getSimpleName();

        log.info("Notification event received. eventClass={}", eventName);

        try {
            T event = deserializer.deserialize(message, eventClass, schema);

            Notification notification = mapperFunction.apply(event);

            createNotificationUseCase.execute(notification)
                    .subscribe(
                            saved -> log.info(
                                    "Notification created from event. notificationId={}, eventClass={}, status={}",
                                    saved.id(),
                                    eventName,
                                    saved.status()
                            ),
                            error -> log.error(
                                    "Error creating notification from event. eventClass={}, reason={}",
                                    eventName,
                                    error.getMessage(),
                                    error
                            )
                    );

        }
        catch (Exception e) {
            log.error(
                    "Error consuming notification event. eventClass={}, reason={}",
                    eventName,
                    e.getMessage(),
                    e
            );
        }
    }
}