public class Device {
    private boolean isOn;

    public void turnOn() {
        isOn = true;
        checkStatus();
    }

    public void turnOff() {
        isOn = false;
        checkStatus();
    }

    public boolean isOn() {
        return isOn;
    }

    public void checkStatus() {
        System.out.println("Device status: " + (isOn ? "ON" : "OFF"));
    }

    public static void changeAllStatus(Device[] devices, boolean on) {
        for (Device d : devices) {
            if (on) d.turnOn();
            else d.turnOff();
        }
    }
    public static int poweredOnCount(Device[] devices) {
        int count = 0;
        for (Device device : devices) {
            if (device.isOn()) count++;
        }
        return count;
    }
}