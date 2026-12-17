package org.acme;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/plans")
public class PlanResource {
    @POST
    public Plan solve(Plan plan) {
        return plan;
    }
}
