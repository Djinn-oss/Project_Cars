# Cars Project (Assignment 1)

A simple Java project that demonstrates OOP basics: classes, objects, encapsulation, constructors, getters/setters, and static members.

## About the `Cars` Class
The `Cars` class represents a car with private attributes (`name`, `color`, `mileage`, `isManual`, `maxSpeed`) and a static counter (`totalCars`).

### Features
- **Encapsulation**: All fields are `private` with public getters and setters.
- **Validation**: `setMileage()` prevents negative mileage values.
- **Constructors**: Includes both a no-argument constructor and a parameterized constructor.
- **Methods**:
  - `drive(double km)` — increases the car's mileage.
  - `travelTime(double km)` — calculates estimated travel time based on `maxSpeed`.
  - `Cars.getTotalCars()` — static method that returns the total number of created cars.

## Files
- `src/objects_cars/Cars.java` — Car class implementation.
- `src/objects_cars/Main.java` — Creates objects, takes user input via `Scanner`, and prints results.

## How to Run
```bash
javac src/objects_cars/*.java
java -cp src objects_cars.Main
