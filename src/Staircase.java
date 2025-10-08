public class Staircase {
    private byte allFloors; //contains the value of total floors in the staircase minus the ground floor

    public Staircase(Input input) {
        this.allFloors = input.numberOfFloors(
                "Please enter the number of floors (1-10): ", (byte)1, (byte)10);
    }

    public byte getAllFloors() {
        return allFloors;
    }
}
