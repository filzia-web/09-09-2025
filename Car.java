public class Car {
    //property class
    int numDoors;
    boolean isElectric;

    //Constructor
    public Car() {
        numDoors = 5;
        isElectric = true;    
     }

     public Car(int numDoors, boolean isElectric) {
        this.isElectric = isElectric;
        this.numDoors = numDoors;
    }
    //getter
    //setter
    //method
    public void print() {
        System.out.println("numDoors: " + numDoors);
        System.out.println("isElectric: " + isElectric);
    }
    }
