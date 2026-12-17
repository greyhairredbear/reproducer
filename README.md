# SmallRye OpenAPI: field-level `@Schema(implementation = ...)` merges with the referenced schema

A field-level `@Schema(implementation = ...)` is merged with the schema of the referenced class instead of referencing it. This gives wrong `nullable` values and overwrites the shared component schema. There are two bugs.

## Bug 1: the component schema is overwritten

Issue: https://github.com/smallrye/smallrye-open-api/issues/2772

Affected versions: 4.3.5 and 4.4.1.

When the class that declares the field has a class-level `@Schema`, the field's `description` and `nullable` are written into the component schema of the referenced class. All other fields that reference this component get the same `nullable` value. The type of the referenced schema does not matter.

In this reproducer, `Depot` has a class-level `@Schema`. `Depot.location` overwrites `components.schemas.Location`, and the required `Visit.location` gets the `nullable` value of `Depot.location`. On 4.3.5, `Visit.location` becomes nullable.

## Bug 2: `nullable = true` is lost for array schemas

Issue: https://github.com/smallrye/smallrye-open-api/issues/2773

Affected versions: 4.4.1. Version 4.3.5 is correct.

When the referenced class has an array schema, `nullable = true` on the field gives `"nullable": false`. Fields that reference an object schema keep `"nullable": true`.

In this reproducer, `Depot.location` gets `"nullable": false`. To see only this bug, remove the class-level `@Schema` from `Depot`.

## Run

```shell
mvn clean package -Dsmallrye-open-api.version=4.4.1   # or 4.3.5
jq '.components.schemas | {Location, visit: .Visit.properties.location, depot: .Depot.properties.location}' target/openapi/openapi.json
```
