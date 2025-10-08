public class Elevator {

    private boolean moving; //checks if the elevator is moving
                            //the elevator is moving when it has sending or calling instructions
                            //the elevator is stopping when it arrives at an instruction, or it has no instructions
    private byte currentFloor; //elevator current floor

    public Elevator() {
        this.currentFloor = 0;
        stopMoving();
    }

    public byte getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(byte currentFloor) {
        this.currentFloor = currentFloor;
    }

    //with this we can display multiple states of the elevator
    public boolean isMoving() {
        return moving;
    }

    protected void startMoving() {
        this.moving = true;
    }

    protected void stopMoving() {
        this.moving = false;
    }
}

