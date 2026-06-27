package org.example.DesignPatterns.BehaviouralDesignPatterns.MementoDesignPattern;

import java.util.Stack;

public class Demo {
    static void main() {
        TextEditor te = new TextEditor();
        EditorHistory history = new EditorHistory();

        te.setText("Hello");
        System.out.println("Typed: "+ te.getText());
        history.push(te.save());

        te.setText("Hello World!");
        System.out.println("Typed: "+te.getText());
        history.push(te.save());

        te.setText("Hello World! Welcome to Memento Design Pattern");
        System.out.println("Typed: "+ te.getText());

        Memento previousState = history.pop();
        te.restore(previousState);
        System.out.println("Undo: "+ te.getText());

        previousState = history.pop();
        te.restore(previousState);
        System.out.println("Undo: "+ te.getText());

    }
}

class TextEditor{
    private String text;
    public void setText(String text){
        this.text = text;
    }

    public String getText(){
        return text;
    }

    public Memento save(){
        return new Memento(text);
    }

    public void restore(Memento memento){
        this.text = memento.getText();
    }
}

class Memento{
    private final String text;
    public Memento(String text){
        this.text = text;
    }
    public String getText(){
        return text;
    }
}

class EditorHistory{
    private Stack<Memento> history = new Stack<>();

    public void push(Memento m){
        history.push(m);
    }

    public Memento pop(){
        if(!history.empty()){
            return history.pop();
        }
        return null;
    }
}
