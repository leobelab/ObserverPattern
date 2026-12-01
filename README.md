# ObserverPattern
I have used the attached links of Refactoring Guru and a Medium blog about the ObserverPattern to apply the solution for this use case.
The first one is the one that you showed on class, but I didn't get if we needed an interface for publishers, subscribers or both. That's why the Medium link helped me more.
I suppose that this is because there are many ways to implement this pattern with more or less coupling or with a higher or lower cohesion.

# What is playing a role in this implementation of the Observer design pattern?
In this implementation we have 3 classes and 2 interfaces. The class *WeatherStation* is just a Publisher or a Shop as in the example that we saw in class. This class *WeatherStation* is concrete and then we have a generic Publisher class that in fact is an interface caller *Publisher* which only offers an added step to access to methods from the concrete publisher. The meaning of this generic *Publisher* interface is the division of actions among all publishers, despite only having one in this exercise. Then, the *Subscriber* interface has a similar role but for subscribers, that in this case are *CurrentConditionsDisplay* and *TemperatureAlert*. The *Subscriber* interface allow the publisher to notify all users only calling the subscriber's interface and indirectly connect with subscribers, instead of directly notify them.

# How this design achieves loose coupling and supports the addition of new observers?
This image from *Wikipedia* expresses very well how can we understand cohesion and coupling:

<img width="611" height="525" alt="coupling_cohesion" src="https://github.com/user-attachments/assets/cce5e905-1a08-413c-92f9-39db76a6a108" />


The b) image expresses how our implementation would have been without interfaces, a set of connections between both subscribers and the publisher.
What the a) image shows us is how the introduction of two interfaces, one for publishers and another one for subscribers, lead us to a more structured architecture where coupling is low and cohesion high. 
The new subscribers are defined as *Subscriber*s and added by a publisher class (in this case *WeatherStation*) on its list of observers. These are later called by the *notifySubscribers* method of *WeatherStation* to run a *Subscriber*'s method called *update* that runs on each subscribed component (CurrentConditionsDisplay and TemperatureAlert) displaying data and warnings.

https://refactoring.guru/design-patterns/observer
https://medium.com/@aashigangrade06/observer-design-pattern-0ee836b1b0d8
