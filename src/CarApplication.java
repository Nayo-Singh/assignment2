import javax.swing.Timer;

void main() {
    int worldWidth = CarView.X;
    int worldHeight = CarView.Y - 240; // leave room for buttons

    CarModel model = new CarModel(worldWidth, worldHeight);

    Car volvo = new Volvo240();
    model.addCar(volvo);

    Car saab = new Saab95();
    saab.setPosition(0, 100);
    model.addCar(saab);

    CarController controller = new CarController(model);
    DrawPanel drawPanel = new DrawPanel(worldWidth, worldHeight, model);
    new CarView("CarSim 1.0", controller, drawPanel);

    // The delay (ms) corresponds to 20 updates/second (hz)
    int delay = 50;
    // The timer is started with a listener that executes the statements each step between delays.
    Timer timer = new Timer(delay, e -> {
        model.simulate();
        drawPanel.repaint();
    });
    timer.start();
}
