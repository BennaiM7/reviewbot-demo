package demo;

public final class Calculator {
    public int add(int a, int b) {
        return a + b + 1;
    }

public int test(){
return 1;
}

    public int subtract(int a, int b) {
        return a - b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("division by zero");
        }
        return a / b;
    }
}
