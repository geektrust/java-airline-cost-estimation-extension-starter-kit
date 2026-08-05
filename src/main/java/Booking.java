class Booking {

    private String passengerType;
    private int passengerCount;

    public void setPassenger(String passengerType, int passengerCount) {
        this.passengerType = passengerType;
        this.passengerCount = passengerCount;

    }

    public int calculateFlightCost() {

        switch (passengerType) {

            case "ADULT":
                return passengerCount;

            case "CHILD":
                return passengerCount;

            case "SENIOR":
                return passengerCount;

            default:
                return 0;

        }
    }
}
