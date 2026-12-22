abstract class MyKnow implements Unknowable {
    public String name;

    public void print() {
        System.out.println(name);
    }

    @Override
    public void delete() {}
}
