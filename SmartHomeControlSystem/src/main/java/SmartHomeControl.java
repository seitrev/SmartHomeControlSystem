public class SmartHomeControl {
    public static void main(String[] args) {
        System.out.println("==== Smart Home Control System ====\n");
        AirConditioner ac1 = new AirConditioner();

        LampShade lamp1 = new LampShade(100, "Yellow");
        LampShade lamp2 = new LampShade(lamp1);

        Television tv1 = new Television(1, 10);

        Microwave mw1 = new Microwave();

        Device[] devices = { ac1, lamp1, lamp2, tv1, mw1 };

        //turning all devices ON
        System.out.println("All Devices ON:");
        Device.changeAllStatus(devices, true);
        System.out.println("Currently Powered On Devices: " + Device.poweredOnCount(devices) + "\n");

        //turning all devices OFF
        System.out.println("All Devices OFF:");
        Device.changeAllStatus(devices, false);
        System.out.println("Currently Powered On Devices: " + Device.poweredOnCount(devices));

    }
}
