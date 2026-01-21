public class TV {
    private boolean on;
    private int channel;
    private int volume;
    //Down below is a constructor
    /*
    This is an example
    public void Circle() {
    } <-- This is not a constructor, because the void makes it a return type. So if you're making a
    constructor, make sure it does NOT have a return type like void.
     */
    public TV(){ /* This is kinda redundant since these values are kinda set automatically
        on = false; // Maybe if you need to specify tho, idk
        channel = 0;
        volume = 0;
        */
    }



    public boolean isOn(){
        return on;
    }

    public int getChannel(){
        return channel;
    }

    public int getVolume() {
        return volume;
    }
    //Everything above are getters

    public void turnOn(){
        on = true;
    }

    public void turnOff(){
        on = false;
    }

    public void setChannel(int newChannel) {
        if (on) // <-- Saying IF the TV is turned on
            channel = newChannel;
    }

    public void setVolume(int newVolume) {
        if (on)
            volume = newVolume;
    }

    public void channelUp() {
        channel++; //This increases it by one, and ONE only
    }

    public void channelDown() {
        channel--; //This decreases down by one, and ONE only
    }

    public void volumeUp() {
        volume++;
    }

    public void volumeDown() {
        volume--;
    }
}
