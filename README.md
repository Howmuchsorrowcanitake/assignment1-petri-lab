# assignment1-petri-lab
# Petri Lab: Grow Your First Colony

## 1. What the program does

This project is a simple Java simulation of microbes growing in a Petri dish. The `Microbe` class represents an individual microbe that can eat, use energy through metabolism, divide when it has enough energy, and die when its energy reaches zero. The `PetriDish` class stores microbes in an array and manages the simulation through ticks, allowing microbes to live, grow, and reproduce. The `Main` class demonstrates the simulation, while `PetriTests` checks whether the program works correctly in normal, boundary, and invalid cases.

## 2. How to compile and run



## 3. Screenshots

### Main output

The following screenshots demonstrate the simulation, including the initial microbes, cell division, death, and final results.

![Main output, start](docs/screenshots/main1.png)
![Main output, division and death](docs/screenshots/main2.png)
![Main output, division and death](docs/screenshots/main3.png)
![Main output, division and death](docs/screenshots/main4.png)
![Main output, final results](docs/screenshots/main5.png)
### Tests

The test program checks different behaviors of the Microbe and PetriDish classes.

![All tests passing](docs/screenshots/tests.png)

**Test results:** 23 passed, 0 failed.

## 4. Questions

### Why is there no setter for species, energy, and generation?

There are no public setters for these fields because they should follow specific rules. Species should not change after a microbe is created because it represents its type. Energy must be changed only through methods such as `eat()`, `live()`, and `divide()` to keep it within valid limits. Generation is updated automatically when a microbe divides, so it should not be changed manually. This helps protect the data and maintain the correct behavior of the program.

### Why does tick() save `before`?

The `tick()` method saves the initial number of microbes in the variable `before` before starting the simulation. This is important because microbes can divide during a tick and create new microbes. By using the original count, the method processes only the microbes that existed at the beginning of that tick. Newly created microbes will start living and dividing from the next tick. This prevents new microbes from dividing multiple times during the same tick.

### A bug I met and how I fixed it

One issue I encountered was making sure that microbes did not divide more than once during a single tick. When a microbe divides, a new microbe is added to the Petri dish array. If the loop used the changing number of microbes, newly created microbes could also be processed immediately. I fixed this by saving the initial number of microbes in the `before` variable and using it as the loop limit. This made the simulation behave correctly and prevented unexpected divisions.
