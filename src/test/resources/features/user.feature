Feature: User API

Scenario: Get valid user
  When I call user API with id 2
  Then response status should be 401

Scenario: Get invalid user
  When I call user API with id 999
  Then response status should be 401