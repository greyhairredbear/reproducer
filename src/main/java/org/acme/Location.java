package org.acme;

import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import com.fasterxml.jackson.annotation.JsonFormat;

@Schema(type = SchemaType.ARRAY, implementation = Double.class, minItems = 2, maxItems = 2,
        example = "[40.5044403760272, -76.37894009358867]",
        description = "Array of two elements: latitude and longitude, in that order.")
@JsonFormat(shape = JsonFormat.Shape.ARRAY)
public class Location {
    public double latitude;
    public double longitude;
}
