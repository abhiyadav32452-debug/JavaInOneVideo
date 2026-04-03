/*package com.engineeringdigest.javaInOneVideo;
interface MyCamera2{
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("Good Morning");
    }
    default void record4kVideo(){
        greet();
        System.out.println("Recording in 4K...");
    }
}

interface Wifi2{
    String[] getNetworks();
    void connectToNetworks(String network);
}
class MyCellPhone2{
    void callNumber(int phoneNumber){
        System.out.println("calling "+ phoneNumber);
    }
    void pickCall()
    {
        System.out.println("Connecting...");
    }
}

class MySmartPhone2 extends MyCellPhone2 implements MyWifi2, MyCamera2{
    public void takeSnap(){
        System.out.println("Taking snap");
    }
    public void recordVideo(){
        System.out.println("Taking Snap");
    }

}

public String[] getNetworks(){
    System.out.println("Getting list of networks");
    String[] networksList ={"Harry", "Prashanth", "Anjali56"};
    return networksList;
}
public void connectToNetworks(String network) {
    System.out.println("Connecting to" + networks);
}
public class cwh_59_polymorphism {
    public static void main(String[] args) {
        MyCamera2 cam1 = new MySmartPhone2();
        // cam1.getNetworks();--->  NotALLOWED
        cam1.record4kVideo();
    }
}*/
