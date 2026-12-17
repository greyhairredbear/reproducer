package org.acme;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(description = "A depot.") // <-- removing this fixes the Location component
public class Depot {
    @Schema(nullable = true, description = "The location of the depot.",
            implementation = Location.class)
    public Location location;
}
