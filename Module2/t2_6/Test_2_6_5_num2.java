interface Message {
    int maxSize = 100;

    void send();
    void delete(int number);
    String read(int number);
}
