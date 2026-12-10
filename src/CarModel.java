import java.util.ArrayList;
import java.util.List;

/*
 * The model: owns the cars and the size of the world, and runs the simulation.
 */
public class CarModel {
    // Size of a car in the world (also size of car images)
    private static final int CAR_WIDTH = 100;
    private static final int CAR_HEIGHT = 60;

    private int width;
    private int height;
    private List<Car> cars = new ArrayList<>();

    public CarModel(int width, int height) {
        this.width = width;
        this.height = height;
    }


    private static final int MAX_CARS = 10;

    public boolean addCar(Car car) {
        if (cars.size() >= MAX_CARS) {
            return false;
        }

        cars.add(car);
        return true;
    }

    public boolean addCarAtRandomPosition(Car car) {
        int x = (int) (Math.random() * (width - CAR_WIDTH + 1));
        int y = (int) (Math.random() * (height - CAR_HEIGHT + 1));
        car.setPosition(x, y);
        return addCar(car);
    }

    public void removeCar() {
        if (!cars.isEmpty()) {
            cars.removeLast();
        }
    }


    // Read-only list of the cars
    public List<Car> getCars() {
        return List.copyOf(cars);
    }

    // One simulation step: move every car and turn it around at the world's edges
    public void simulate() {
        int maxX = width - CAR_WIDTH;
        int maxY = height - CAR_HEIGHT;
        for (Car car : cars) {
            car.move();
            if (car.getX() < 0 || car.getX() > maxX || car.getY() < 0 || car.getY() > maxY) {
                // clamp(value, min, max) keeps the value within range (min, max)
                int newX = Math.clamp(car.getX(), 0, maxX);
                int newY = Math.clamp(car.getY(), 0, maxY);
                car.setPosition(newX, newY);
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                car.startEngine();
            }
        }
    }

    public void gasAll(double amount) {
        for (Car car : cars) car.gas(amount);
    }

    public void brakeAll(double amount) {
        for (Car car : cars) car.brake(amount);
    }

    public void turnLeftAll() {
        for (Car car : cars) car.turnLeft();
    }

    public void turnRightAll() {
        for (Car car : cars) car.turnRight();
    }

    public void startAll() {
        for (Car car : cars) car.startEngine();
    }

    public void stopAll() {
        for (Car car : cars) car.stopEngine();
    }

    public void turboOnAll() {
        for (Car car : cars) {
            if (car instanceof Turbo t) t.setTurboOn();
        }
    }

    public void turboOffAll() {
        for (Car car : cars) {
            if (car instanceof Turbo t) t.setTurboOff();
        }
    }
}
