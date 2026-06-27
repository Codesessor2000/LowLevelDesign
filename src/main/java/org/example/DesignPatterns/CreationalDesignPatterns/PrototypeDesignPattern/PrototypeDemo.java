package org.example.DesignPatterns.CreationalDesignPatterns.PrototypeDesignPattern;

public class PrototypeDemo {
    static void main() {
        CharacterFactory cf = new CharacterFactory();
        Character c1 = cf.getPrototypeCharacter();
        System.out.println(c1);

        Character c2 = cf.getPCharacterWithNewLevel(20);
        System.out.println(c2);

        Character c3 = cf.getPCharacterWithAttackPowerAndName("samruddhi", 20000);
        System.out.println(c3);

        Character c4 = cf.getPCharacterWithNewHealth(20);
        System.out.println(c4);
    }
}

class Character implements Cloneable {
    private String name;
    private int health;
    private int attackPower;
    private int level;

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public Character(String name, int health, int attackPower, int level) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.level = level;
    }

    @Override
    public Character clone() throws CloneNotSupportedException {
        return (Character) super.clone();   //this creates a shallow copy. we can also create deep copy
    }

    @Override
    public String toString() {
        return "Character{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", attackPower=" + attackPower +
                ", level=" + level +
                '}';
    }
}
class CharacterFactory{
    private Character prototypeCharacter;

    public Character getPrototypeCharacter() {
        prototypeCharacter = new Character("chaitanya", 100, 1000, 10);
        return prototypeCharacter;
    }

    public Character getPCharacterWithNewLevel(int level){
        Character character = getPrototypeCharacter();
        character.setLevel(level);
        return character;
    }

    public Character getPCharacterWithNewHealth(int health){
        Character character = getPrototypeCharacter();
        character.setHealth(health);
        return character;
    }

    public Character getPCharacterWithAttackPowerAndName(String name, int attackpower){
        Character character = getPrototypeCharacter();
        character.setAttackPower(attackpower);
        character.setName(name);
        return character;
    }
}
