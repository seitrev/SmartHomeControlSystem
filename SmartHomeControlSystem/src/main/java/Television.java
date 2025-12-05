public class Television extends Device {
    private int channel;
    private int volume;

    public Television(int channel, int volume) {
        this.channel = channel;
        this.volume = volume;
    }

    public void setChannel(int channel) {
        this.channel = channel;
        checkStatus();
    }

    public void setVolume(int volume) {
        this.volume = volume;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        if (isOn()) {
            System.out.println("Television ON | Channel: " + channel + " | Volume: " + volume + "%");
        } else {
            System.out.println("Television OFF");
        }
    }
}
