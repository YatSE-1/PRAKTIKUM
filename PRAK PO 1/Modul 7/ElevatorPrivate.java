public class ElevatorPrivate {
    public static void main(String[] args) {
        Elevator myElevator = new Elevator();
        myElevator.runElevator();
    }
}
class Elevator {
    private int currentFloor = 1;
    private boolean doorOpen = false;
    private void openDoor() {
        doorOpen = true;
        System.out.println("Door Open");
    }
    private void closeDoor() {
        doorOpen = false;
        System.out.println("Door Close");
    }
    private void goUp() {
        if (!doorOpen) {
            currentFloor++;
            System.out.println("Going Up");
        }
    }
    private void goDown() {
        if (!doorOpen && currentFloor > 1) {
            currentFloor--;
            System.out.println("Going Down");
        }
    }
    private int getFloor() {
        return currentFloor;
    }
    private void setFloor(int floor) {
        currentFloor = floor;
    }
    public void runElevator() {
        openDoor();
        closeDoor();
        goUp();
        goUp();
        goUp();
        openDoor();
        closeDoor();
        goDown();
        openDoor();
        closeDoor();
        goDown();
        int curFloor = getFloor();
        System.out.println("Current Floor: " + curFloor);
        setFloor(curFloor + 1);
        openDoor();
    }
}