package org.example.OOPS.demopackage;

public class Person{
    void greet(Person person){
        System.out.println("Hello: "+ person);
    }
    void introduce(){
        greet(this);
    }
    @Override
    public String toString(){
        return "I am a Person instance";
    }
}
