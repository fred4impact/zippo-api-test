Feature: Get postcode information using Zippopotam.us API
  As a 3rd party developer
  I want to get location details using US and GB postcodes
  so that i can assert valid response

  Background:
    Given The Zippopotam API is Accessible

  @Success
  Scenario Outline: Get information for valid postcodes
    When I request details for country "<country>" and postal code "<postalcode>"
    Then The response status code should be 200
    And The country should be "<expectedCountry>"
    And The place name should be "<expectedPlace>"
    And The state should be "<expectedState>"

    Examples:
      | country | postalcode | expectedCountry | expectedPlace | expectedState |
      | us      | 90210      | United States   | Beverly Hills | California    |
      | gb      | SW1A 1AA   | United Kingdom  | London        | England       |


  @Negative
  Scenario Outline: Get information for invalid postcodes
    When I request details for country "<country>" and postal code "<postalcode>"
    Then The response status code should be 404

    Examples:
      | country | postalcode  | comment                       |
      | us      | 00000       | Invalid US zip code           |
      | gb      | INVALID123  | Invalid GB postcode           |
