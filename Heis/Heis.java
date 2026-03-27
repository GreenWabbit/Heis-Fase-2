Import static java.lang.System.*;


class elevator{
    int currentFloor;
    Door door;
}
    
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

