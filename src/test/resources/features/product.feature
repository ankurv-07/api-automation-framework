Feature: Product CRUD Flow

  Scenario: Full product lifecycle

    When I create product dynamically
    Then validate product API

    When I fetch created product
    Then validate product API

    When I update the product
    Then validate product API

    When I delete the product
    Then validate product API