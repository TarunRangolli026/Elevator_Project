package P;
import java.util.Collections;
import java.util.Scanner;
import java.util.TreeSet;

interface Eleoperations{
    void addRequest(int floor);
    void start();
}
class Ele implements Eleoperations {
    private int currentfloor=0;
    private String direction="IDLE";
    private TreeSet<Integer> uprequest=new TreeSet<>();
    private TreeSet<Integer> downrequest=new TreeSet<>(Collections.reverseOrder());

    public void addRequest(int floor){
        if(floor==currentfloor){
            System.out.println("Already at Current floor"+floor);
            return;
        }
        if(floor>currentfloor){
            uprequest.add(floor);
        }
        else{
            downrequest.add(floor);
        }
        System.out.println("Request added for floor"+floor);
    }
    public void start(){
        while(! uprequest.isEmpty()||! downrequest.isEmpty()){
            if(! uprequest.isEmpty()){
                direction="UP";
                moveUp();
            }
            else if(! downrequest.isEmpty()){
                direction="DOWN";
                moveDown();
            }
        }
        direction="IDLE";
        System.out.println("Elevator is now idle at Floor"+currentfloor);
    }
    private void moveUp(){
        while(! uprequest.isEmpty()){
            int nextfloor=uprequest.pollFirst();
            moveToFloor(nextfloor);
        }
    }
    private void  moveDown(){
        while(! downrequest.isEmpty()){
            int nextfloor=downrequest.pollFirst();
            moveToFloor(nextfloor);
        }
    }
    private void moveToFloor(int targetFloor){
        while(currentfloor<targetFloor){
            currentfloor++;
            logstatus();
            sleep();
        }
        while(currentfloor>targetFloor){
            currentfloor++;
            logstatus();
            sleep();
        }
        System.out.println("Stopping at floor"+currentfloor);
        sleep();
    }
    private void logstatus(){
        System.out.println("Current Floor:"+currentfloor+"Direction"+direction);
    }

    private void sleep(){
        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
public class Elemain {
    public static void main(String[] args) {
        Ele ele=new Ele();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter floor requests[-1 to stops]");
        while (true) {
            int floor = sc.nextInt();
            if (floor == -1)
                break;
            ele.addRequest(floor);
        }
        ele.start();
        sc.close();
    }
}



