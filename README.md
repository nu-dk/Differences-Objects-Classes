# CSC 272 Discussion 1 - DK

In my own words, I understand a class as a framework or template, and an object is the instantiated thing built from that framework. In Java, a class defines the data and behavior that an object can have using fields, constructors, and methods. These are shared across all objects created from that class. An object is a specific instance of that class that exists while the program runs. Oracle explains this by describing a class as the structure that defines data and methods, while objects are created from that class and used in the program.

When defining a class, I think of it like an assembly line that sets up the structure for building a car, while the object is the actual car created from that structure. We are not hard defining every detail, like color, model, or speed, but we know each car will have those properties, so we design the class to accept different values. In Java, this means one class can be used to create many different objects. Oracle’s tutorials also describe a class as a blueprint for objects and explain that objects contain related state and behavior.

The biggest difference is that a class is the definition, while an object is the usable instance. A class by itself does not do anything until objects are created from it. We define the structure in the class, but we interact with actual data through objects. Also, objects have their own instance data, while the class defines what that data should look like. This is important because object-oriented programming depends on reusable class definitions and objects interacting at runtime. Oracle also notes that instance variables belong to each object, while class-level members marked static are shared across all instances.

In my example program, I used a Pokemon class and created objects like Pikachu and Charmander. The class defined the shared structure, but each object had its own Pokédex number, level, attacks, and evolutions. This made the difference clear because the class stayed the same, while each object stored different values.

References

Oracle. (n.d.). Lesson: Classes and objects. The Java Tutorials. https://docs.oracle.com/javase/tutorial/java/javaOO/index.html

Oracle. (n.d.). Lesson: Object-oriented programming concepts. The Java Tutorials. https://docs.oracle.com/javase/tutorial/java/concepts/

Oracle. (n.d.). Creating objects. The Java Tutorials. https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html

Oracle. (n.d.). Summary of creating and using classes and objects. The Java Tutorials. https://docs.oracle.com/javase/tutorial/java/javaOO/summaryclasses.html