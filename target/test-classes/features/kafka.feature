Feature: Kafka Event Validation

  Scenario: Validate product event

    When I create product dynamically
    Then validate product API
    Then I validate kafka event from topic "product-topic"