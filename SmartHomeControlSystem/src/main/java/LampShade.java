public class LampShade extends Device {
    private int brightness;
    private String lightColor;

    public LampShade(int brightness, String lightColor) {
        this.brightness = brightness;
        this.lightColor = lightColor;
    }

    public LampShade(LampShade lampShadeCopy) {
        this.brightness = lampShadeCopy.brightness;
        this.lightColor = lampShadeCopy.lightColor;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        checkStatus();
    }

    public void setLightColor(String lightColor) {
        this.lightColor = lightColor;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        if (isOn()) {
            System.out.println("Lamp Shade ON | Brightness: " + brightness + "% | Color: " + lightColor);
        } else {
            System.out.println("Lamp Shade OFF");
        }
    }
}
