package com.nikhilmaru.carebuddy;



public class Medicine {
    private String name;
    private String time;
    private String dosage;
    private String frequency;

    public Medicine(String name, String time, String dosage, String frequency) {
        this.name = name;
        this.time = time;
        this.dosage = dosage;
        this.frequency = frequency;
    }

    public String getName() { return name; }
    public String getTime() { return time; }
    public String getDosage() { return dosage; }
    public String getFrequency() { return frequency; }
}


