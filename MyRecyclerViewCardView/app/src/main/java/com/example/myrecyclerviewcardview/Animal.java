package com.example.myrecyclerviewcardview;
public class Animal {
    private String name;
    private String description;
    private String averageAge;
    private int imageResId;

    public Animal(String name, String description, String averageAge, int imageResId) {
        this.name = name;
        this.description = description;
        this.averageAge = averageAge;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getAverageAge() { return averageAge; }
    public int getImageResId() { return imageResId; }
}