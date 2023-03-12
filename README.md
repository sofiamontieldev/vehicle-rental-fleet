# Collections

The purpose of this exercise is to train you to use Java colleciton framework using the Stream API and lambda expressions.

Duration: **60** minutes

## Description

In this exercise you need to develop an entity class hierarchy composition 
to store data of agency’s vehicles park and orders.
The class diagram of the Domain model:
![domain_classes_uml.png](domain_classes_uml.png)

Next you need to implement the content of `Agency` class which holds list of `Vehicle` and list of `Order`.
`Agency` class implements two interfaces: `Find` and `Search`.
You have to implement all methods of these interfaces:

## Details

Procced to class `Agency` and implement the following methods:

* `public void addVehicle(Vehicle vehicle)`  
Adds a vehicle to list of vehicles.

* `public void addOrder(Order order)`  
Adds a order to list of orders.

Next please implement all the methods of interface `Find`.

* `Set<String> findMakers()`  
Returns a set of makers of vehicles which are contained in all the orders.  

* `Set<BodyType> findBodytypes()`  
Returns a set of body types of vehicles which are contained in all the orders.

* `Map<String, List<Vehicle>> findVehicleGrouppedByMake()`  
Returns a map of pairs:  
{ `make`, `list of vehicles which are procuded by this make, which are contained in all the orders` }

* `List<Client> findTopClientsByPrices(List<Client> clients, int maxCount)`  
Returns first maxCount clients which made orders on the maximum sum by price.
	
* `List<Client> findClientsWithAveragePriceNoLessThan(List<Client> clients, int average)`  
Returns all the clients which made orders on the total average price not less than `average`.
	
* `List<Vehicle> findMostOrderedVehicles(int maxCount)`  
Returns first maxCount vehicles which are most ordered among all the orders.

And finally implement all the methods of interface `Sort`.

* `List<Vehicle> sortByID()`  
Return a new list of vehicles sorted by id.  

* `List<Vehicle> sortByYearOfProduction()`  
Return a new list of vehicles sorted by yearOfProduction.   

* `List<Vehicle> sortByOdometer()`  
Return a new list of vehicles sorted by odometer.   

> Note.
When you implement methods of interface `Find` and `Sort` **you have to use Stream API**.

You can find all the method which you have to implement in the following files:
src\test\resources\entity-methods.txt 
src\test\resources\collections-methods.txt 
