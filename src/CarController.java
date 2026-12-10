/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    private CarModel model;

    public CarController(CarModel model) {
        this.model = model;
    }

    public void gas(int percent) {
        model.gasAll(percent / 100.0);
    }

    public void brake(int percent) {
        model.brakeAll(percent / 100.0);
    }

    public void turnLeft() {
        model.turnLeftAll();
    }

    public void turnRight() {
        model.turnRightAll();
    }

    public void startAll() {
        model.startAll();
    }

    public void stopAll() {
        model.stopAll();
    }

    public void turboOn() {
        model.turboOnAll();
    }

    public void turboOff() {
        model.turboOffAll();
    }


    public void addRandomCar() {
        Car car;

        if (Math.random() < 0.5) {
            car = new Volvo240();
        } else {
            car = new Saab95();
        }

        int position = model.getCars().size();

        car.setPosition((position % 4) * 120, (position / 4) * 70);

        model.addCar(car);
    }

    public void removeCar() {
        model.removeCar();
    }

}
