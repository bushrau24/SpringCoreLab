package com.nit.SpringCoreCustomeAnnotationTask_5;



public class App 
{
    public static void main( String[] args )
    {
        System.out.println("----- Vehicle Details -----");
        
        Class<Vehicle> vehicle = Vehicle.class;
        
        VehicleInfo info = vehicle.getAnnotation(VehicleInfo.class);
        
        System.out.println("Brand : "+info.brand());
        System.out.println("Model : "+info.model());
        System.out.println("Year : "+info.manufactureYear());
        
     
        
    }
}
