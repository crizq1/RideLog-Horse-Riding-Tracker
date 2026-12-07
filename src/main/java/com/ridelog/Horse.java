package com.ridelog;

/** Stores basic information about a horse in the rider's stable. */
public class Horse {
    private String name;
    private int age;
    private String breed;

    public Horse(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBreed() { return breed; }

    @Override
    public String toString() {
        return name + " (" + breed + ", " + age + " years)";
    }
}
