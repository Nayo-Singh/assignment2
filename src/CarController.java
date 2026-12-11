import javax.swing.Timer;
import java.util.List;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private static final int DELAY = 50;

    private CarModel model;
    private CarView view;
    private Timer timer;

    public CarController() {
        model = new CarModel(CarView.WORLD_WIDTH, CarView.WORLD_HEIGHT);

        model.addCar(CarFactory.createVolvo240());

        Car saab = CarFactory.createSaab95();
        saab.setPosition(0, 100);
        model.addCar(saab);

        view = new CarView("CarSim 1.0", this);
        timer = new Timer(DELAY, e -> {
            model.simulate();
            view.render(model.getCars());
        });
    }

    public void start() {
        timer.start();
        view.render(model.getCars());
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

    public void addCar() {
        model.addCarAtRandomPosition(CarFactory.createRandomCar());
    }

    public void removeCar() {
        model.removeCar();
    }
}
