package StrategyDesign.withStrategyPattern;
import StrategyDesign.withStrategyPattern.Strategy.SportsDriveStrategy;

public class OffRoadVehicle extends Vehicle{
    public OffRoadVehicle(){
        super( new SportsDriveStrategy());
    }
}