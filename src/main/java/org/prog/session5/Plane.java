package org.prog.session5;

public class Plane {

    public String flightId;
    public int maxPassengers;
    public int takenPassengers;

    public void printFlightInfo(){
        int precent = takenPassengers * 100 / maxPassengers;
        System.out.println(" Flight Number " + flightId + " has " + precent  + "% seats taken ");
    }
    public void registerPassengers(int passengers){
        if (takenPassengers + passengers > maxPassengers) {
            System.out.println("not enough seats");
        } else  {
            takenPassengers = takenPassengers + passengers;
        }
    }
}
