# ObserverPattern
I have used the attached links of Refactoring Guru and a Medium blog about the ObserverPattern to apply the solution for this use case.
The first one is the one that you showed on class, but I didn't get if we needed an interface for publishers, subscribers or both. That's why the Medium link helped me more.
I suppose that this is because there are many ways to implement this pattern with more or less coupling or with a higher or lower cohesion.

# What is playing a role in this implementation of the Observer design pattern?
In this implementation we have 3 classes and 2 interfaces. The class *WeatherStation* is just a Publisher or a Shop as in the example that we saw in class. This class *WeatherStation* is concrete and then we have a generic Publisher class that in fact is an interface caller *Publisher*. This *Publisher* interface allow us to 

# How this design achieves loose coupling and supports the addition of new observers?
This image from *Wikipedia* expresses very well how can we understand cohesion and coupling:
<img width="604" height="526" alt="image" src="https://github.com/user-attachments/assets/386799f1-ede4-4fbe-92d3-1468227bdefe" />
The b) image expresses how our implementation would have been without interfaces, a set of connections between both subscribers and the publisher.
What the a) image shows us is how the introduction of two interfaces, one for publishers and another one for subscribers, lead us to a more structured architecture where coupling is low and cohesion high. 


https://refactoring.guru/design-patterns/observer
https://medium.com/@aashigangrade06/observer-design-pattern-0ee836b1b0d8
