package org.acme;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

public class Visit {
    @Schema(required = true, description = "The location of this visit.",
            implementation = Location.class)
    public Location location;
}
