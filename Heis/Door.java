class Door {
    enum State {CLOSED, OPENING, OPEN, CLOSING}
    State state;

    void handleDoor() {
        switch (door.state) {
            case OPENING -> door.state = open;
            case OPEN -> door.state = CLOSING;
            case CLOSING -> door.state= CLOSED;
        }
    }
}