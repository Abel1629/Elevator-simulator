//import java.io.IOException;

public class Display {

    private ElevatorTypes type;

    public Display(ElevatorTypes type) {
        this.type = type;
    }

    //we clear the screen, then display the staircase, the HUD and the prompt message of the HUD
    public void fullDisplay(byte allFloors, ElevatorMechanics elevator){
        clearScreen();
        displayStaircase(allFloors, elevator);
        header("HUD");
        promptMessage();
    }

    public void halfDisplay(byte allFloors, ElevatorMechanics elevator){
        clearScreen();
        displayStaircase(allFloors, elevator);
        sendingPrompt();
    }

    public void sendingPrompt(){
        System.out.println("""
        
        Enter the level(s) you would like to send the elevator.
        Enter value -1 to not add more levels.""");
    }

    //displaying the staircase
    private void displayStaircase(byte allFloors, ElevatorMechanics elevator){
        type.roof(); //this is the roof of the building

        for (int currentFloor = allFloors; currentFloor >= 0 ; currentFloor--) //we print every floor
           printElevator(elevator, currentFloor);
    }

    //checks where is the elevator and modifies the staircase so we know where the elevator is
    private void printElevator(ElevatorMechanics elevator, int currentFloor){

        if (elevator.getCurrentFloor() != currentFloor) //if the elevator is not on that floor
            type.closedElevator(currentFloor);

        else if (elevator.getCurrentFloor() == currentFloor && elevator.isMoving()){ //if the elevator is on that floor, but not stopped
            type.movingElevator(currentFloor);
        }

        else if (elevator.getCurrentFloor() == currentFloor && !elevator.isMoving()){ //if the elevator is stopped on that floor
            type.stoppedElevator(currentFloor);
        }

    }

    //prompt message
    private void promptMessage(){
        System.out.println("""
                Enter 'C' to call the elevator
                Enter 'W' to wait
                Enter 'Q' to quit
                """);
    }

    //displays that the character which is typed is wrong
    public void wrongCharacterMessage(){
        System.out.println("Please choose from the given characters! ");
    }

    //displays the exit message
    public void exitMessage(){
        clearScreen();
        System.out.print("""
                ┏━━━━━    ┏━━━━━┓  ┏━━━━━┓  ┏━━━┓   ┏━━━━┓  \\    /  ┏━━━━━
                ┃         ┃     ┃  ┃     ┃  ┃    ┃  ┃   /    \\  /   ┃
                ┃    ━┳━  ┃     ┃  ┃     ┃  ┃    ┃  ┃    \\    \\/    ┣━━━━━
                ┃     ┃   ┃     ┃  ┃     ┃  ┃    ┃  ┃    ┃    ┃┃    ┃
                ┗━━━━━┛   ┗━━━━━┛  ┗━━━━━┛  ┗━━━┛   ┗━━━━┛    ┃┃    ┗━━━━━
                """);
    }

    //clears the screen in the command line
    private void clearScreen(){
        try {
            if (System.getProperty("os.name").contains("Windows"))
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //header
    public void header(String text){
        System.out.println();
        System.out.println(text.toUpperCase());
        for (int i = 0; i < text.length(); i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
