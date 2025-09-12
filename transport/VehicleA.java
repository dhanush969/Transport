package transport;  
public abstract class VehicleA {  
protected String id;  
public  VehicleA (String id) {  
System.out.println("Vehicle () constructor is called");  
}  
public abstract void deliver(String item, String place);  
} 