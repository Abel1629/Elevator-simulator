public class Main {
    public static void main(String[] args) {

        var input = new UserInput();
        var staircase = new Staircase(input);
        var elevator = new ElevatorMechanics(staircase);
        var type = new ElevatorTypesCmd();
        var display = new Display(type);
        char character;

        while (true){
            display.fullDisplay(staircase.getAllFloors(), elevator);

            character = input.characterPressed();

            if (character == 'Q'){
                display.exitMessage();
                break;
            }
            else if (character == 'W'){

            }
            else if (character == 'C'){
                input.callElevatorInput(staircase.getAllFloors(), elevator, display);
            }
            else{
                display.wrongCharacterMessage();
                continue;
            }
            elevator.ascendingMechanism(staircase.getAllFloors());
        }
    }
}