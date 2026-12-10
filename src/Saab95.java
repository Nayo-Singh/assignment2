public class Saab95 extends Car implements Turbo {

    private boolean turboOn;

    public Saab95() {
        super(2, 125, "red");
        turboOn = false;
    }

    public String getName() {
        return "Saab95";
    }

    public void setTurboOn() {
        turboOn = true;
    }

    public void setTurboOff() {
        turboOn = false;
    }

    protected double speedFactor() {
        if (turboOn) {
            return getEnginePower() * 0.01 * 1.3;
        }
        return getEnginePower() * 0.01;
    }
}
