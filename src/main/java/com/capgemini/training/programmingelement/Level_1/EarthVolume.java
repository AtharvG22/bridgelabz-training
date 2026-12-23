package com.capgemini.training.programmingelement;

// 7. Write a Program to compute the volume of Earth in km^3 and miles^3
//
// Hint => Volume of a Sphere is (4/3) * pi * r^3 and radius of earth is 6378 km
//
// O/P => The volume of earth in cubic kilometers is ____ and cubic miles is ____

public class EarthVolume {
    public static void main(String[] args) {
        double radius = 6378;

        double volumeKm = (4.0 / 3) * Math.PI * Math.pow(radius, 3);
        double volumeMiles = volumeKm / Math.pow(1.6, 3);

        System.out.printf(
            "The volume of earth in cubic kilometers is %.2f "
            + "and cubic miles is %.2f",
            volumeKm, volumeMiles
        );
    }
}
