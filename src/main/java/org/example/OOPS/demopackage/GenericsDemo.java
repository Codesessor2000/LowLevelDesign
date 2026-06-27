package org.example.OOPS.demopackage;

public class GenericsDemo {
    static <T> void display(T element){
        System.out.println(element.getClass().getName() + " = " + element);
    }

    static void main() {
        display(11);
        display(true);
        display("Abc");
        display(0.02);

        Test<Integer> test = new Test<>(11);
        System.out.println(test.getObj());
    }
}
class Test<T>{
    T obj;

    Test(T obj){
        this.obj = obj;
    }
    public T getObj(){
        return obj;
    }
}
