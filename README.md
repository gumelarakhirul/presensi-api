# Student Attendance API

A Java API for student and attendance records with a Maven wrapper.

## Start here

[Open `src/main`](src/main)

Compare the student and attendance controllers with [the mobile client](https://github.com/gumelarakhirul/presensi-mobile). Check [pom.xml](pom.xml) for the required Java version.

## Geofence contract

`POST /api/presensi/locate` reads numeric `lat` and `lng` fields and returns plain text, either `IN AREA` or `OUT AREA`. The service accepts latitude first, then builds the geometry in longitude–latitude order. The polygon includes its boundary.

Run `./mvnw -Dtest=GeoServiceTest test` with JDK 17 (Windows: `mvnw.cmd -Dtest=GeoServiceTest test`). This test constructs the geometry service directly and checks a vertex, an interior point, reversed coordinates and an exterior point.
