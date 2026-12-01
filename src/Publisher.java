public interface Publisher {
    void subscribeSubscriber(Subscriber var1);

    void unsubscribeSubscriber(Subscriber var1);

    void notifySubscribers(double var1, double var3, double var5);
}
