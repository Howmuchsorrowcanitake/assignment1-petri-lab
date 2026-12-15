# assignment1-petri-lab
# Petri Lab: Grow Your First Colony

## 1. What the program does

This project is a Java simulation of microbes growing in a Petri dish. The `Microbe` class represents an individual microbe that eats, uses energy through metabolism, divides when it has enough energy, and dies when its energy reaches 0. The `PetriDish` class stores microbes in an array and manages the simulation through ticks, allowing microbes to live, grow, and reproduce. The `Main` class demonstrates the simulation, while `PetriTests` checks whether the program works correctly in normal, boundary, and invalid cases.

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

**Why’s there no setter for species, Energy, and generation?**
There are no public setters for them because they should follow specific rules. 
Species should not change after a microbe is created because it directly represents its type. Energy must be changed only through methods, including eat(), live(), and divide(), to keep it within valid limits. The generation is updated automatically when a microbe divides; therefore, it should not be modified manually. This helps protect data and ensures the program functions correctly. 

**Why does tick() save before?**
Before the simulation begins, the tick() method stores the initial number of microbes in a variable. This is important because, during a single step (tick), microbes may divide and produce new individuals. By using this initial value, the method processes only those microbes that existed at the start of the current step. Any new microbes will begin to “live” and divide starting from the next step. This prevents new microbes from dividing multiple times within the same step.

**A bug I met and how I fixed it**
One issue I faced was making sure that microbes did not divide more than once during a single tick. When a microbe divides, a new microbe is added to the Petri dish array. If the loop used the changing number of microbes, newly created microbes could also be processed immediately. I fixed this by saving the initial number of microbes in the `before` variable and using it as the loop limit. This made the simulation behave correctly and prevented unexpected divisions.




(made by Danara Zamanbekova, an Astana IT University student of the IT-2606 group)
