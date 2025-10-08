import java.util.Scanner;

public class UserInput implements Input {

    private Scanner scanner = new Scanner(System.in);

    //asks the user how many floors will have the staircase
    @Override
    public byte numberOfFloors(String prompt, byte min, byte max){

        byte value;
        while(true){
            System.out.print(prompt);
            value = scanner.nextByte();

            if (value >= min && value <= max)
                break;

            System.out.println("The number of floors must be between " + min + " and " + max + "!");
        }
        return value;
    }

    //the user inputs a character
    public char characterPressed(){
        char character = scanner.next().charAt(0);
        character = Character.toUpperCase(character);
        return character;
    }

    //we ask the user to enter the floors where he would like to go with the elevator
    //this gives us a boolean array, where we store all the floors that the elevator needs to go
    public void callElevatorInput(byte allFloors, ElevatorMechanics elevator, Display display){
        display.halfDisplay(allFloors, elevator);
        while (true){
            short value;
            do{
                value = scanner.nextShort();
                if (value <= allFloors && value >= -1)
                    break;
                System.out.println("The value must be between -1 and " + allFloors + "!");
            }while (value > allFloors || value < -1);

            if (value == -1)
                break;
            else{
                elevator.setCallQueue(value);
            }
        }
    }
}
