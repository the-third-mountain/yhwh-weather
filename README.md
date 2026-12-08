# Cloud and Fire

Cloud and Fire is a native Android weather app. Search by city or postal code
to see current conditions, the next eight hours, and a seven-day forecast. Tap
the unit button to switch between Fahrenheit and Celsius. A successful
forecast stays readable when the network is unavailable.

The app sends the search text to [Open-Meteo Geocoding](https://open-meteo.com/en/docs/geocoding-api)
and uses the selected coordinates to request the [Open-Meteo Forecast API](https://open-meteo.com/en/docs).
Location search uses GeoNames data through Open-Meteo. The app uses no Android
location permissions.

## Build

With JDK 21 and Android SDK platform 36 installed, run `make build`. The APK
lands in `build/outputs/apk/debug/yhwh-weather-debug.apk`. Run `make check` for
Android lint. On NixOS, use the provided `shell.nix` for the SDK if needed.
