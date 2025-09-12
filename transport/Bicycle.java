package transport;  
public class Bicycle extends VehicleA {  
public Bicycle(String id) {  
super(id);  
System.out.println("Bicycle() constructor called");  
}  
@Override  
public void deliver(String item, String place) {  
System.out.println("Deliver " + item + " to " + place + " by Bicycle."); }  
}  
