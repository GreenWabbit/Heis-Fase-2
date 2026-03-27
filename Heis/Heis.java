Import static java.lang.System.*;


public class elevator{
    int currentFloor;
    Door door;

    
while (true) {
    processNextStep();
    Thread.sleep(1000); /simulerer tid
}

void processNextStep() {
    if (door.state != CLOSED) {
        handleDoor();
        return;
    }

    if (!queue.isEmpty()) [
        moveElevator();
    ]
}

 void moveElevator(RequestQueue queue) {
        Request req = queue.peek();

        if (currentFloor < req.floor) {
            currentFloor++;
        } else if (currentFloor > req.floor) {
            currentFloor--;
        } else {
            queue.poll(); // ferdig
            door.setOpening(); // bedre enn direkte state
        }
    }

}
