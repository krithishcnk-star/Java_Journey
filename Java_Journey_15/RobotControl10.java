
abstract class RobotModule {

    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void identifyModule() {
        System.out.println("Module ID: " + moduleId);
    }

    abstract void initialize();

    abstract void executeOperation();
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    void initialize() {
        System.out.println("Navigation Module Initialized");
    }

    void executeOperation() {
        System.out.println("Robot is navigating to the destination");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    void initialize() {
        System.out.println("Object Detection Module Initialized");
    }

    void executeOperation() {
        System.out.println("Robot is detecting surrounding objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    void initialize() {
        System.out.println("Obstacle Avoidance Module Initialized");
    }

    void executeOperation() {
        System.out.println("Robot is detecting and avoiding obstacles");
    }
}

public class RobotControl10 {
    public static void main(String[] args) {

        Navigation n = new Navigation(101);

        ObjectDetection o = new ObjectDetection(102);

        ObstacleAvoidance a = new ObstacleAvoidance(103);

        System.out.println("NAVIGATION MODULE");
        n.identifyModule();
        n.initialize();
        n.executeOperation();

        System.out.println("\nOBJECT DETECTION MODULE");
        o.identifyModule();
        o.initialize();
        o.executeOperation();

        System.out.println("\nOBSTACLE AVOIDANCE MODULE");
        a.identifyModule();
        a.initialize();
        a.executeOperation();
    }
}
