# Petri Lab: Grow Your First Colony

## 1. What the program does

This program shows the life of a small colony of microbes in a Petri dish. Microbes can eat, use energy, divide and die. The dish keeps them in an array and moves time tick by tick. All data is private, so other code cannot put wrong values in it.

## 2. How to compile and run

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

Java 17 or newer is required.

## 3. Screenshots

Main output:

![Main 1](docs/screenshots/out-1.png)
![Main 2](docs/screenshots/out-2.png)
![Main 3](docs/screenshots/out-3.png)
![Main 4](docs/screenshots/out-4.png)

All tests passing:

![Tests](docs/screenshots/out-5.png)

Class diagram: 

![docs/classes.png](docs/classes.png)

## 4. In my own words

Why are there no setters for species, energy and generation?
Species does not change, so it is final. Energy changes only when the microbe eats, lives one tick or divides. Generation is set when a new microbe is born. Setters would let other code break these rules.

Why does tick() save before?
New microbes are added during the tick, so count gets bigger. before keeps the old number. So new microbes start only in the next tick.

**A bug I met:**
I had small syntax errors and typos in my code. For example, I forgot to close a bracket, and the compiler showed an error when I ran `javac -d out src/*.java`. I read the error message, found the line with the problem and fixed it. After that the program compiled and ran without problems. My IDE also showed the warning "Missing package statement: 'src'", but it was not a real error, so I ignored it. I compiled and ran the program from the terminal, and the warning did not affect it.

## 5. AI use

Tool: Claude (Anthropic).
Used for: learning Java syntax and this topic, seeing an example of how to write a PlantUML diagram, finding problems in my code and getting a code review.
