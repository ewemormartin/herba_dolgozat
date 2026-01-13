/*
 * File: PlantController.java
 * Név: Ewemor Martin
 * Dátum: 2026.01.03.
 */
package com.example.controllers;

import com.example.models.Plant;
import com.example.models.PlantResponse;
import com.example.views.PlantView;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class PlantController {

    private static final String API_URL = "http://localhost:8000/api/herbs";

    private final PlantView view;
    private final HttpClient client;
    private final Gson gson;

    public PlantController() {
        this.view = new PlantView();
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public void start() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("API hiba: " + response.statusCode());
                return;
            }

            PlantResponse plantResponse =
                    gson.fromJson(response.body(), PlantResponse.class);

            List<Plant> plants = plantResponse.getData();
            view.printPlants(plants);

        } catch (Exception e) {
            System.out.println("Hiba: " + e.getMessage());
        }
    }
}
