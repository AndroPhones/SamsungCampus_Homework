class A {
    private B b;

    A() {
        System.out.print("A");
        b = new B();
        System.out.print("B");
    }

    A(B b) {
        this.b = b;
        System.out.print("Ab");
    }

    A(int i) {
        b = new B(i);
        System.out.print("Ai");
    }
}

class B {
    B() {
        System.out.print("B");
    }

    B(int i) {
        this();
        System.out.print("i");
    }
}
