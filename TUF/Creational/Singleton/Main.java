package TUF.Creational.Singleton;

public class Main {
    public static void main(String args[]){
        Logger instance1 = Logger.getLogInstance();
        Logger instance2 = Logger.getLogInstance();
        System.out.println(instance1);
        System.out.println(instance2);
    }
}
