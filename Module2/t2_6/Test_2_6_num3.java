class MyClass implements Drawable {
    public boolean drawing;

    @Override
    public void draw() {}

    public void start() {
        drawing = true;
    }

    public void stop() {
        drawing = false;
    }
}
