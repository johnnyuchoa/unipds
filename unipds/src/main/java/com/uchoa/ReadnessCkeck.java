package com.uchoa;

import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.rest.client.inject.RestClient;

public class ReadnessCkeck implements HealthCheck {

    @RestClient
    StarWarsService starWarsService;

    @Override
    public HealthCheckResponse call() {
        if(starWarsService.getStarship().contains(starWarsService.MSG_ERROR))
            return HealthCheckResponse.down("ERROR");
        else
            return HealthCheckResponse.up("OK");
    }
}
