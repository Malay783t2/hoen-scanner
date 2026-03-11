package com.skyscanner;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    private List<SearchResult> searchResults = new ArrayList<>();

    public static void main(final String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public String getName() {
        return "hoen-scanner";
    }

    @Override
    public void initialize(final Bootstrap<HoenScannerConfiguration> bootstrap) {
        // nothing needed here
    }

    @Override
    public void run(HoenScannerConfiguration configuration,
            Environment environment) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        InputStream hotels = getClass().getResourceAsStream("/hotels.json");
        InputStream cars = getClass().getResourceAsStream("/rental_cars.json");

        List<SearchResult> hotelResults = mapper.readValue(hotels, new TypeReference<List<SearchResult>>() {
        });

        List<SearchResult> carResults = mapper.readValue(cars, new TypeReference<List<SearchResult>>() {
        });

        searchResults.addAll(hotelResults);
        searchResults.addAll(carResults);

        environment.jersey().register(new SearchResource(searchResults));
    }
}