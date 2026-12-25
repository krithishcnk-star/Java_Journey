
abstract class SmartDevice {

    final int deviceId;

    SmartDevice(int id) {
        deviceId = id;
    }

    void identifyDevice() {
        System.out.println("Device ID: " + deviceId);
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device is switched OFF");
    }
}

class Light extends SmartDevice {

    Light(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Light is glowing");
    }
}

class Fan extends SmartDevice {

    Fan(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Fan is rotating");
    }
}

class AirConditioner extends SmartDevice {

    AirConditioner(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Air Conditioner is cooling");
    }
}

public class SmartHome7 {
    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner ac = new AirConditioner(103);

        System.out.println("LIGHT");
        l.identifyDevice();
        l.switchOn();
        l.switchOff();

        System.out.println("\nFAN");
        f.identifyDevice();
        f.switchOn();
        f.switchOff();

        System.out.println("\nAIR CONDITIONER");
        ac.identifyDevice();
        ac.switchOn();
        ac.switchOff();
    }
}
