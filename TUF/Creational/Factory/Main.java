package TUF.Creational.Factory;

interface Logistics {
    void send();
}

class Air implements Logistics{
    @Override
    public void send(){
        System.out.println("sending by air");
    }
}

class Road implements Logistics{
    @Override
    public void send(){
        System.out.println("sending by Road");
    }
}
class Train implements Logistics{
    @Override
    public void send(){
        System.out.println("sending by Train");
    }
}

class LogisticsFactory{                                               //with factory pattern:we handle object management on our side 
    public static Logistics getLogistics(String mode){                //and client code does not know anything about the objects
        if(mode=="air")
                return new Air();
        else if(mode=="train")
                return new Train();
        else
            return new Road();
    }
}

class LogisticsService{
    // public void send(String mode){                       //without factory - we want to made this code object independent -(client code)
    //     if(mode=="air"){                                 //this is violation of SOLID PRINCIPLES  
    //         Logistics logistics = new Air();
    //         logistics.send();
    //     }else if ..same for train and same for road
    // }

    public void send(String mode){                         //now this code remains same forever, how much extra ways we add like water way etc....
        Logistics logistics = LogisticsFactory.getLogistics(mode);
        logistics.send();
    }
}



public class Main {
    public static void main(String[] args) {

        LogisticsService service = new LogisticsService();

        service.send("air");     // sending by air
        service.send("train");   // sending by Train
        service.send("road");    // sending by Road
    }
}



//example : payment gateway - razorpay,credit card,cash etc   notification service : sms,email,whatsapp etc


//pros : supports OCP,SRP(factory class : object creation) , increases flexibiltity , code reusabilty
