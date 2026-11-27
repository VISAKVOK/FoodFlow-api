
# FoodFlow -Requirements

## 1.Project Overview

Food flow is a food ordering and delivery manage system developed using Java spring Boot. It connects customer with restaurant and delivery partners.
Customer can check menus, customize food order, make payments and trick status. 

## 2.User Roles

  - **Customer**: Browse restaurant, manage address, order food, make payments, and review restaurant.
  - **Restaurant owner**: Manage restaurant, open hours , menu category, and food items. View and process orders by their restaurant.
  - **Delivery partner**: View assigned deliveries and updates delivery status.
  - **Admin**: Mange users, roles, restaurant, promotions and system operations. 

## 3.Functional Requirements

  ### Account Management

  - FR-01: User can register and login
  - FR-02: The system must support roles base access control
  - FR-03: Customer save and manage their old address. 

  ### Restaurant and Menu

  - FR-04: Customer can browse available restaurant
  - FR-05: Customer can view restaurant detail, open hours, and menus
  - FR-06: Restaurant owner can manage their restaurant menus
  - FR-07: Customer can select available add on for other menu items

  ### Cart and Orders

  - FR-08: Customer can add, update, and remove their item with cart. 
  - FR-09: A cart can contain item only for one restaurant
  - FR-10: customer can book the old history items again. 
  - FR-11: The system should calculate customer subtotal, delivery fee, discount and total amount. 
  - FR-12: Customers can cancel orders when the cancellation rules allow it.
 
  ### Payment and delivery 
  
  - FR-13: customer can select available payment method 
  - FR-14: The system should record the payment status
  - FR-15: Delivery partners can view assigned deliveries and update delivery status. (Delivery should : Accept, Picked up, Delivered)
  - FR-16: Customer can view their order and delivery status (lived status of food)

  ### Promotion and Reviews

  - FR-17: customer can apply for promote code
  - FR-18: Customers can review a restaurant after a completed delivery and also complain.
  - FR-19: A completed order can have only one reviews.

## Non-functional Requirement

  - NFR-01: Passwords must be stored securely using password hashing.
  - NFR-02: Protected APIs must require authentication.
  - NFR-03: Users must only be allowed to perform actions authorized for their roles.
  - NFR-04: Input data must be validated.
  - NFR-05: The system must avoid inconsistent order and payment records.
  - NFR-06: The API should return clear HTTP status codes and error messages.

## Initial Project scope

The first version will focus on account management, restaurants, menus, carts, orders, payments, deliveries, promotions, and reviews.
Real payment gateway integration (Not Sure Yet), live GPS tracking, in-app chat, and advanced driver-routing algorithms are outside the initial scope.