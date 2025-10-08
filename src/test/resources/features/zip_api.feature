#
#Feature: Retrieve postcode information using Zippopotam.us API
#  As a 3rd party developer
#  I want to retrieve location details using US and GB postcodes
#  So that I can validate that the API returns correct data and handles invalid inputs gracefully
#
#  Background:
#    Given The Zippopotam API is available
#
#  @US
#  Scenario Outline: Retrieve information for a valid US zip code
#    When I request details for country "<country>" and postal code "<postalcode>"
#    Then The response status code should be 200
#    And The country should be "<expectedCountry>"
#    And The place name should be "<expectedPlace>"
#    And The state should be "<expectedState>"
#
#    Examples:
#      | country | postalcode | expectedCountry | expectedPlace | expectedState |
#      | us      | 90210      | United States   | Beverly Hills | California    |
#      | gb      | SW1A 1AA   | United Kingdom  | London        | England       |