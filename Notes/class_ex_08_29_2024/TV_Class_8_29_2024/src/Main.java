public class Main {
    public static void main(String[] args) {
        TV tv = new TV();

        System.out.println(tv.isOn());
        System.out.println(tv.getChannel());
        System.out.println(tv.getVolume());

        //tv.turnOn(); //Let's make a condition where if the TV is off, then you can't turn
        // down or up the volume
        //tv.setChannel(5);
        //tv.setVolume(10);
        tv.setChannel(5);
        tv.setVolume(10);

        //tv.volumeDown();

        System.out.println(tv.isOn());
        System.out.println(tv.getChannel());
        System.out.println(tv.getVolume());


    }
}