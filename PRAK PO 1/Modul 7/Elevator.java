public class Elevator {
    public boolean doorOpen = false;
    public int currentFloor = 1;
    public final int TOP_FLOOR = 5;
    public final int BOTTOM_FLOOR = 1;

    public void openDoor() {
        System.out.println("Opening door.");
        doorOpen = true;
        System.out.println("Door is open.");
    }

    public void closeDoor() {
        System.out.println("Closing door.");
        doorOpen = false;
        System.out.println("Door is closed.");
    }

    public void goUp() {
        if (currentFloor < TOP_FLOOR && !doorOpen) {
            System.out.println("Going up one floor.");
            currentFloor++;
            System.out.println("Floor: " + currentFloor);
        } else {
            System.out.println("Cannot go up.");
        }
    }

    public void goDown() {
        if (currentFloor > BOTTOM_FLOOR && !doorOpen) {
            System.out.println("Going down one floor.");
            currentFloor--;
            System.out.println("Floor: " + currentFloor);
        } else {
            System.out.println("Cannot go down.");
        }
    }

    public void setFloor(int desiredFloor) {
        if (desiredFloor < BOTTOM_FLOOR || desiredFloor > TOP_FLOOR) {
            System.out.println("Invalid floor.");
            return;
        }

        if (doorOpen) {
            System.out.println("Please close the door first.");
            return;
        }

        while (currentFloor != desiredFloor) {
            if (currentFloor < desiredFloor) {
                goUp();
            } else {
                goDown();
            }
        }
    }

    public int getFloor() {
        return currentFloor;
    }

    public boolean checkDoorStatus() {
        return doorOpen;
    }

    public static void main(String[] args) {
        Elevator elevator = new Elevator();

        elevator.closeDoor();
        elevator.setFloor(3);
        elevator.openDoor();
    }
}