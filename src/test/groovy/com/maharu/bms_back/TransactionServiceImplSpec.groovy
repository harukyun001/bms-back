package com.maharu.bms_back

import com.maharu.bms_back.entity.TransactionEntity
import com.maharu.bms_back.repository.TransactionRepository
import com.maharu.bms_back.request.RegisterTransactionRequest
import com.maharu.bms_back.response.RegisterTransactionResponse
import com.maharu.bms_back.service.Impl.TransactionServiceImpl
import com.maharu.bms_back.service.TransactionService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ContextConfiguration
import spock.lang.Specification
import spock.mock.DetachedMockFactory

import java.math.BigDecimal
import java.time.LocalDate

@SpringBootTest
@ContextConfiguration(classes = [BmsBackApplication])
class TransactionServiceImplSpec extends Specification {

    @Autowired
    TransactionService transactionService

    DetachedMockFactory detachedMockFactory = new DetachedMockFactory()

    TransactionRepository transactionRepository = detachedMockFactory.Mock(TransactionRepository)

    def setup() {
        // Replace the real repository with mock in the service
        ((TransactionServiceImpl) transactionService).transactionRepository = transactionRepository
    }

    def "should register transaction successfully"() {
        given: "a valid transaction request"
        def request = new RegisterTransactionRequest(
            transactionDate: LocalDate.now(),
            transactionType: 1,
            amount: BigDecimal.valueOf(100.00),
            paymentType: 1,
            description: "Test transaction"
        )

        and: "mocked repository returns 1 (success)"
        transactionRepository.registerTransaction(_ as TransactionEntity) >> 1

        when: "registering the transaction"
        def response = transactionService.registerTransaction(request)

        then: "response should indicate success"
        response.status == 200
        response.message == "Transaction registered successfully"
    }

    def "should handle registration failure"() {
        given: "a valid transaction request"
        def request = new RegisterTransactionRequest(
            transactionDate: LocalDate.now(),
            transactionType: 1,
            amount: BigDecimal.valueOf(50.00),
            paymentType: 2,
            description: "Failed transaction"
        )

        and: "mocked repository returns 0 (failure)"
        transactionRepository.registerTransaction(_ as TransactionEntity) >> 0

        when: "registering the transaction"
        def response = transactionService.registerTransaction(request)

        then: "response should indicate failure"
        response.status == 500
        response.message == "Failed to register transaction"
    }

    def "should map request fields to entity correctly"() {
        given: "a transaction request"
        def request = new RegisterTransactionRequest(
            transactionDate: LocalDate.of(2023, 5, 5),
            transactionType: 2,
            amount: BigDecimal.valueOf(250.50),
            paymentType: 3,
            description: "Mapped transaction"
        )

        and: "mocked repository captures the entity"
        TransactionEntity capturedEntity
        transactionRepository.registerTransaction(_ as TransactionEntity) >> { TransactionEntity entity ->
            capturedEntity = entity
            1
        }

        when: "registering the transaction"
        transactionService.registerTransaction(request)

        then: "entity should be mapped correctly"
        capturedEntity.transactionDate == request.transactionDate
        capturedEntity.transactionType == request.transactionType
        capturedEntity.amount == request.amount
        capturedEntity.paymentType == request.paymentType
        capturedEntity.description == request.description
    }
}
