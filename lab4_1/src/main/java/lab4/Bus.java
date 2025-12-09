package lab4;

// Автобус – перевозить будь-яких пасажирів
class Bus extends Vehicle<Human> {
    public Bus(int maxSeats) {
        super(maxSeats);
    }
}

// Таксі – перевозить будь-яких пасажирів
class Taxi extends Vehicle<Human> {
    public Taxi(int maxSeats) {
        super(maxSeats);
    }
}

// Пожежна машина – тільки пожежників
class FireTruck extends Vehicle<Firefighter> {
    public FireTruck(int maxSeats) {
        super(maxSeats);
    }
}

// Поліцейська машина – тільки поліцейських
class PoliceCar extends Vehicle<Policeman> {
    public PoliceCar(int maxSeats) {
        super(maxSeats);
    }
}
