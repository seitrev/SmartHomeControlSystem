public class Microwave extends Device {
    private int timer;
    private int temperature;

    public Microwave() {
        this.timer = 0;
        this.temperature = 0;
    }

    public void setTimer(int timer) {
        this.timer = timer;
        checkStatus();
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        if (isOn()) {
            System.out.println("Microwave ON | Timer: " + timer + "s | Temp: " + temperature + "°C");
        } else {
            System.out.println("Microwave OFF");
        }
    }
}