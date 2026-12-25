Feature:

    Background:
        Given The user is on the login page
        @smoke
        Scenario: Successful login with valid credentials
            When The user logs in with "standard_user" and "secret_sauce"
            Then The products page should be displayed
            @negative
            Scenario Outline: Login fails with message <errorMessage>
                When The user logs in with "<username>" and "<password>"
                Then The error message should contain "<errorMessage>"

                Examples:
                |username|password|errorMessage|
                |standard_user|yanlisPass|do not match|
                |locked_out_user|secret_sauce|locked out|
