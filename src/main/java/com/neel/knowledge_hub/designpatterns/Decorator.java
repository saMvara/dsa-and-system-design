package com.neel.knowledge_hub.designpatterns;

public class Decorator {
    
    public interface BaseCar {
        void feature();
    }

    public class Car implements BaseCar {

        @Override
        public void feature() {
            System.out.println("Car can go on road");
        }

    }

    public abstract class SpecialCar implements BaseCar {
        BaseCar baseCar;

        public SpecialCar(BaseCar baseCar) {
            this.baseCar = baseCar;
        }

        @Override
        public void feature() {
            baseCar.feature();
        }

    }

    public class FlyingCar extends SpecialCar {
    
            public FlyingCar(BaseCar baseCar) {
                super(baseCar);
            }

        public void feature() {
            baseCar.feature();
            System.out.println("car can fly");
        }

    }

    public static void main(String[] args) {
        Decorator decorator = new Decorator();
        BaseCar car = decorator.new Car();
        //car.feature();
        SpecialCar flyingCar = decorator.new FlyingCar(car);
        flyingCar.feature();
    }
}
