/*
* File: PlantController.java
* Név: Ewemor Martin
* Datum: 2026.01.03.
*/

package com.example.views;

import com.example.models.Plant;
import java.util.List;

public class PlantView {
    public void printPlants(List<Plant> plants) {
        System.out.println("Mező:  id    | name");
        System.out.println("Típus: int   | string");
        System.out.println("-----------------------");

        for (Plant plant : plants) {
            System.out.printf("       %-5d | %s%n", plant.getId(), plant.getName());
        }
        
        System.out.println("-----------------------");
    }
}
