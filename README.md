# Coffee Observer System

This project implements the Observer Design Pattern to manage coffee batch notifications between a producer and multiple baristas.


## Overview

The system facilitates communication between a Subject (Cafeteria/Producer) and Observers (Baristas). When the producer registers a new batch of coffee, all subscribed baristas receive an automatic notification.


### Key Features
* __Automated Notifications__: Baristas are notified instantly through the update method when a new batch is set.

* __Profile Management__: Each Barista object maintains a list of its active subscriptions, allowing for a "profile view" of their connected cafeterias.

* __Type Safety__: The system uses concrete class instantiation to avoid common compilation errors associated with abstract types.

### Usage Example

1. Instantiate a concrete Cafeteria and Barista.

2. Register the barista to the cafeteria's observer list.

3. Update the batch information to trigger the notification flow.
