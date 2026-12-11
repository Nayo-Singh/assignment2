import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * This class represents the full view of the MVC pattern of your car simulator.
 * It initializes with being center on the screen and attaching its controller in its state.
 * It communicates with the Controller by calling its methods when an action fires in
 * its components.
 **/

public class CarView {
    public static final int X = 800;
    public static final int Y = 800;
    // Area where cars drive
    public static final int WORLD_WIDTH = X;
    public static final int WORLD_HEIGHT = Y - 240;

    private JFrame frame = new JFrame();

    // The controller member
    private CarController controller;

    private DrawPanel drawPanel = new DrawPanel(WORLD_WIDTH, WORLD_HEIGHT);

    private JPanel controlPanel = new JPanel();

    private JPanel gasPanel = new JPanel();
    private JSpinner gasSpinner;
    private int gasPercent = 50;
    private JLabel gasLabel = new JLabel("Amount of gas");

    private JButton gasButton = new JButton("Gas");
    private JButton brakeButton = new JButton("Brake");
    private JButton leftButton = new JButton("← Left ←");
    private JButton rightButton = new JButton("→ Right →");
    private JButton turboOnButton = new JButton("Turbo on");
    private JButton turboOffButton = new JButton("Turbo off");

    private JButton startButton = new JButton("Start all cars");
    private JButton stopButton = new JButton("Stop all cars");

    private JButton addCarButton = new JButton("Add car");
    private JButton removeCarButton = new JButton("Remove car");

    // Constructor
    public CarView(String frameName, CarController controller) {
        this.controller = controller;
        initComponents(frameName);
    }

    // Show the cars
    public void render(List<Car> cars) {
        drawPanel.setCars(cars);
        drawPanel.repaint();
    }

    // Sets everything in place and fits everything
    private void initComponents(String title) {
        frame.setTitle(title);
        frame.setPreferredSize(new Dimension(X, Y));
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        frame.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasPercent, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
            gasPercent = (int) ((JSpinner) e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        frame.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2, 4));

        controlPanel.add(gasButton, 0);
        controlPanel.add(brakeButton, 1);
        controlPanel.add(turboOnButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.add(addCarButton, 6);
        controlPanel.add(removeCarButton, 7);
        controlPanel.setPreferredSize(new Dimension((X / 2) + 4, 200));
        frame.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);


        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        frame.add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        frame.add(stopButton);

        // actionListeners for all buttons
        gasButton.addActionListener(e -> controller.gas(gasPercent));
        brakeButton.addActionListener(e -> controller.brake(gasPercent));
        leftButton.addActionListener(e -> controller.turnLeft());
        rightButton.addActionListener(e -> controller.turnRight());
        turboOnButton.addActionListener(e -> controller.turboOn());
        turboOffButton.addActionListener(e -> controller.turboOff());
        startButton.addActionListener(e -> controller.startAll());
        stopButton.addActionListener(e -> controller.stopAll());
        addCarButton.addActionListener(e -> controller.addCar());
        removeCarButton.addActionListener(e -> controller.removeCar());

        // Make the panel layout more compact
        frame.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Center the frame
        frame.setLocation(dim.width / 2 - frame.getSize().width / 2, dim.height / 2 - frame.getSize().height / 2);
        // Make the frame visible
        frame.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
