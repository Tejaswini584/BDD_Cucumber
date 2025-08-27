Feature: User Registration

  As a new user
  I want to register on the website
  So that I can create an account successfully
@Sanity

  Scenario Outline: Successful registration with valid details
    Given the user is on the registration page
    When the user enters "Pratyush" as first name
    And the user enters "Das" as last name
    And the user enters "9556959930" as phone
    And the user enters "daspratyush444@example.com" as email
    And the user enters "shreeHari Nagar, Ankuli" as address
    And the user enters "Berhampur" as city
    And the user enters "Odisha" as state
    And the user enters "760010" as postal code
    And the user selects "INDIA" as country
    And the user enters "<username>" as username
    And the user enters "<password>" as password
    And the user enters "<confirmPassword>" as confirm password
    And the user clicks on submit button
    Then the registration should be successful

    Examples:
      | username      | password    | confirmPassword |
      | pkdbiki123    | Test@12345  | Test@12345      |
      | Biki987       | Biki@2025   | Biki@2025       |

