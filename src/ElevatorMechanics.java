public class ElevatorMechanics extends Elevator {
    public boolean[] callQueue; //it will store the calls of the elevator
    private boolean firstInstruction; //checks if it is the first instruction after the elevator is not moving
    public short globalMaximum;
    public short globalMinimum;

    public boolean ascending;


    public ElevatorMechanics(Staircase staircase) {
        this.callQueue = new boolean[staircase.getAllFloors() + 1];
        this.firstInstruction = true;
        this.ascending = true;
        this.globalMaximum = -1;
        this.globalMinimum = (short) (staircase.getAllFloors() + 1);
    }


    public void ascendingMechanism(byte allFloors){
        if (isFirstInstruction()){
            if (globalMaximum > getCurrentFloor())
                setAscending(true);
            else if (globalMinimum < getCurrentFloor())
                setAscending(false);
        }


        if (!isAscending() && callQueue[getCurrentFloor()] && globalMinimum != getCurrentFloor()){
            stopMoving();
            callQueue[getCurrentFloor()] = false;
        }

        else if (isAscending() && globalMaximum >= getCurrentFloor()){
            if (globalMaximum == getCurrentFloor()){
                stopMoving();
                setAscending(false);
                globalMaximum = -1;
                setFirstInstruction(true);
                callQueue[getCurrentFloor()] = false;
            }
            else{
                setFirstInstruction(false);
                startMoving();
                setAscending(true);
                up(allFloors);
            }
        }
        else if (!isAscending() && globalMinimum <= getCurrentFloor()){
            if (globalMinimum == getCurrentFloor()){
                stopMoving();
                setAscending(true);
                globalMinimum = (short)(allFloors + 1);
                setFirstInstruction(true);
                callQueue[getCurrentFloor()] = false;
            }
            else {
                setFirstInstruction(false);
                startMoving();
                setAscending(false);
                down();
            }
        }
    }

    //we get the inputs from the user where he wants to send the elevator
    //we store these values to the elevators callQueue array
    //it is important not to give entirely the input values to our callQueue, because there still can be instructions
    //stored in our queue, so those would be deleted. This is why we use the for loop
    public void setCallQueue(short value){
        this.callQueue[value] = true;
        if (globalMaximum < value)
            globalMaximum = value;
        if (globalMinimum > value)
            globalMinimum = value;
    }

    //sending the elevator up with one floor
    private void up(byte allFloors){
        if ((byte) (this.getCurrentFloor() + 1) <= allFloors)
            this.setCurrentFloor((byte) (this.getCurrentFloor() + 1));
        else
            this.setCurrentFloor(allFloors);
    }

    //sending the elevator down with one floor
    private void down(){
        if (this.getCurrentFloor() - 1 >= 0)
            this.setCurrentFloor((byte) (this.getCurrentFloor() - 1));
        else this.setCurrentFloor((byte) 0);
    }

    public boolean isFirstInstruction() {
        return firstInstruction;
    }

    private void setFirstInstruction(boolean firstInstruction) {
        this.firstInstruction = firstInstruction;
    }

    private boolean isAscending() {
        return this.ascending;
    }

    private void setAscending(boolean ascending) {
        this.ascending = ascending;
    }
}
