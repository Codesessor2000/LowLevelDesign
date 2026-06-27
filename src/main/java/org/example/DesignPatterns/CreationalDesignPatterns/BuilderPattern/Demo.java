package org.example.DesignPatterns.CreationalDesignPatterns.BuilderPattern;

public class Demo {
    static void main() {
        Car.CarBuilder cb = new Car.CarBuilder();
        Car car1 = cb.setColor("red")
                .setEngine("Double Engine")
                .setSeats(4)
                .setWheels(3)
                .setSunroof(true)
                .setNavigationSystem(true).build();
        System.out.println(car1);

        Car car2 = cb.setColor("Yellow")
                .setEngine("1000cc")
                .setWheels(6)
                .setSunroof(false).build();
        System.out.println(car2);
    }
}

class Car{
    private String engine;
    private int wheels = 4;
    private int seats = 5;
    private String color = "Black";
    private boolean sunroof = false;
    private boolean navigationSystem = false;

    public Car(CarBuilder carBuilder) {
        this.engine = carBuilder.engine;
        this.wheels = carBuilder.wheels;
        this.seats = carBuilder.seats;
        this.color = carBuilder.color;
        this.sunroof = carBuilder.sunroof;
        this.navigationSystem = carBuilder.navigationSystem;
    }

    public String getEngine() {
        return engine;
    }

    public int getWheels() {
        return wheels;
    }

    public int getSeats() {
        return seats;
    }

    public String getColor() {
        return color;
    }

    public boolean isSunroof() {
        return sunroof;
    }

    public boolean isNavigationSystem() {
        return navigationSystem;
    }

    public static class CarBuilder{
        private String engine;
        private int wheels;
        private int seats;
        private String color;
        private boolean sunroof;
        private boolean navigationSystem;

        public CarBuilder setEngine(String engine){
            this.engine = engine;
            return this;
        }
        public CarBuilder setWheels(int wheels){
            this.wheels = wheels;
            return this;
        }
        public CarBuilder setSeats(int seats){
            this.seats = seats;
            return this;
        }
        public CarBuilder setColor(String color){
            this.color = color;
            return this;
        }
        public CarBuilder setSunroof(boolean sunroof){
            this.sunroof = sunroof;
            return this;
        }
        public CarBuilder setNavigationSystem(boolean navigationSystem){
            this.navigationSystem = navigationSystem;
            return this;
        }
        public Car build(){
            return new Car(this);
        }

    }

    @Override
    public String toString() {
        return "Car{" +
                "engine='" + engine + '\'' +
                ", wheels=" + wheels +
                ", seats=" + seats +
                ", color='" + color + '\'' +
                ", sunroof=" + sunroof +
                ", navigationSystem=" + navigationSystem +
                '}';
    }
}
