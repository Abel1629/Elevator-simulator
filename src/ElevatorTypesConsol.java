public class ElevatorTypesConsol implements ElevatorTypes {
    //we use this to be able to demonstrate the elevators in the console
    @Override
    public void closedElevator(int currentFloor){
        System.out.print("""
                ┃                 ┃
                ┃                 ┃
                ┃      ┏━━━┓      ┃
                ┃      ┃ ┃ ┃      ┃
                ┃      ┗━━━┛      ┃
                """);
    }

    @Override
    public void movingElevator(int currentFloor){
        System.out.print("""
                ┃                 ┃
                ┃        ┃        ┃
                ┃      ┏━━━┓      ┃
                ┃      ┃ ┃ ┃      ┃
                ┃      ┗━━━┛      ┃
                """);
    }

    @Override
    public void stoppedElevator(int currentFloor){
        System.out.print("""
                ┃                 ┃
                ┃        ┃        ┃
                ┃      ┏━━━┓      ┃
                ┃      ┃   ┃      ┃
                ┃      ┗━━━┛      ┃
                """);
    }

    @Override
    public void roof() {
        System.out.print("""
                   ━━━━━━━━━━━    \s
                  /           \\  \s
                 /             \\ \s
                /               \\\s
               /━━━━━━━━━━━━━━━━━\\
               """);
    }
}
