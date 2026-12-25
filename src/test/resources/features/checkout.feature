Feature: Checkout
Background:
            Given The user is on the login page
            When The user logs in with "standard_user" and "secret_sauce"
            Then The products page should be displayed
            When The user adds the product to the cart
            Then The cart should contain "1" item
    @smoke
    Scenario: Successful order
        Given The user opens the cart
        When The user proceeds to checkout
        When The user enters "test" and "test" and "test" as customer information
        When The user completes the order
        Then The confirmation message should be "Thank you for your order!"
    @negative
    Scenario Outline: Checkout fails when "<errorMessage>"
        Given The user opens the cart
        When The user proceeds to checkout
        When The user enters "<firstName>" and "<lastName>" and "<zipCode>" as customer information
        Then The error message should contain "<errorMessage>"

        Examples:
        |firstName|lastName|zipCode|errorMessage|
        | |dilsiz|12345|First Name is required|
        |elif| |12345|Last Name is required|
        |elif|dilsiz| |Postal Code is required|
