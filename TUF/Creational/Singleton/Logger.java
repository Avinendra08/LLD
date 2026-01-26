package TUF.Creational.Singleton;

//Singleton pattern ensures that only one instance of a class is created throughout the entire application,
//and provides a global access point to that instance.
// Database Connection Pool
// You don’t want to create a new DB connection every time you query — too heavy!
// You just want one shared connection manager used everywhere.

// Logger
// Every part of your app logs messages.
// You don’t want multiple loggers writing to the same file independently — it’ll mess up logs.
// You just want one central Logger instance.

// Configuration Manager
// App settings (like API keys, URLs, ports) should be loaded once and reused everywhere.


//eager loading - it is thread safe
public class Logger {
    private static final Logger logInstance = new Logger();
    private Logger(){
    }
    public static Logger getLogInstance(){
        return logInstance;
    }
}

//adv : eager loading is thread safe bcs object is getting initialised at class loading time
//drawback is also the same, all of the object gets initialised even if we do not need them 
//for example in ola, i want to book bike, do not want to go to ola foods sections - but everything gets initialed



//lazy loading - not thread safe
// public class Logger {
//     private static Logger logInstance ;
//     private Logger(){
//     }
//     public static Logger getLogInstance(){
//         if(logInstance == null){
//             logInstance = new Logger();
//         }
//         return logInstance;
//     }
// }

//drawback : it is not thread safe because object gets initialied at execution time
// advantage is opp of drawback of eager loading


//best ways to implement it:(not so important)
// > synchronised keyword : but it effects system
// > double-checked locking : use if cases with synchronised
// >Bill pugh singleton : nested classes etc(best)

//cons:
//this violates SRP , creates race conditions , consfused with factory patterm nd few more