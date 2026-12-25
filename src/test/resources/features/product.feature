Feature: Product Page
    Background:
            Given The user is on the login page
            When The user logs in with "standard_user" and "secret_sauce"
            Then The products page should be displayed
            @smoke
            Scenario: Product Added
                When The user adds the product to the cart
                Then The cart should contain "1" item
            @smoke
            Scenario: Product Removed
                When The user adds the product to the cart
                When The user removes the product from the cart
                Then The cart should be empty