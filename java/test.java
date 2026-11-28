class Parent {
    static void show() {
        System.out.println("Parent static method");

    }
}

class Child extends Parent {
    static void show() {
        System.out.println("Child static method");
    }
}

public class test {
    public static void main(String[] args) {
        Child obj = new Child();

        obj.show();
    }
}