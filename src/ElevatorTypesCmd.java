public class ElevatorTypesCmd implements ElevatorTypes{
    //we use this to be able to demonstrate the elevators in the cmd
    @Override
    public void closedElevator(int currentFloor){
        System.out.print("""
                |                 |
                |                 |
                |      +---+      |
                |      | | |      |  floor: """ + currentFloor + """
                
                |      +---+      |
                """);
    }

    @Override
    public void movingElevator(int currentFloor){
        System.out.print("""
                |                 |
                |        |        |
                |      +---+      |
                |      | | |      |  floor: """ + currentFloor + """
                
                |      +---+      |
                """);
    }

    @Override
    public void stoppedElevator(int currentFloor){
        System.out.print("""
                |                 |
                |        |        |
                |      +---+      |
                |      |   |      |  floor: """ + currentFloor + """
                
                |      +---+      |
                """);
    }

    @Override
    public void roof() {
        System.out.print("""
                   -----------    \s
                  /           \\  \s
                 /             \\ \s
                /               \\\s
               /-----------------\\
               """);
    }
}
