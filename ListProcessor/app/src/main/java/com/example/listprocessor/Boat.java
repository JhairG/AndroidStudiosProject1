package com.example.listprocessor;
public class Boat {

    // Data Members and Constants
    public static final int Length_Constant = 50;
    public static final int Age_Constant = 10;
    private String make;
    private String regNum;
    private int year;
    private int length;
    private int beam;
    private String fuel;
    private double price;

    // Setters and Getters
    public void setMake(String make){
        this.make = make;
    }
    public void setRegNum(String regNum) {
        this.regNum = regNum;
    }
    public void setYear (int year){
        this.year = year;
    }
    public void setLength (int length){
        this.length = length;
    }
    public void setBeam (int beam){
        this.beam = beam;
    }
    public void setFuel (String fuel){
        this.fuel = fuel;
    }
    public void setPrice (double price){
        this.price = price;
    }
    public String getMake(){
        return make;
    }
    public String getRegNum(){
        return regNum;
    }
    public int getYear(){
        return year;
    }
    public int getLength(){
        return length;
    }
    public int getBeam(){
        return beam;
    }
    public String getFuel(){
        return fuel;
    }
    public double getPrice(){
        return price;
    }

    // Utilizes the DateUtil method to keep track of the current year instead of hard-coding it
    public int getAge() {
        return DateUtil.get_current_year() - this.year;
    }

    // The method uses a condition to determine its luxury tax from the given Boat details
    // This helps display a specific output on the TextView depending on certain requirements
    public double getLuxuryTax(){
        if (this.length >= Length_Constant && this.getAge() <= Age_Constant){
            return this.price * 0.15;
        }
        else {
            return 0.0;
        }
    }

    // Initiates a method to set up a format to display the details
    // Helps keep the code in one place rather than extending it in other activities
    public String boatFormat(){
        return make + ", " + year + ", " + regNum;
    }

} // End Boat


