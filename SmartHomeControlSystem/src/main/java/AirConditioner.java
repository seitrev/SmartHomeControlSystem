public class AirConditioner extends Device {
    private int fanSpeed;
    private int temperature;

    //default constructor
    public AirConditioner() {
        this.fanSpeed = 3;
        this.temperature = 24;
    }

    public void setFanSpeed(int fanSpeed) {
        this.fanSpeed = fanSpeed;
        checkStatus(); //runs for every patch
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        if (isOn()) {
            System.out.println("Air Conditioner ON | Fan Speed: " + fanSpeed + " | Temp: " + temperature);
        } else {
            System.out.println("Air Conditioner OFF");
        }
    }
}
