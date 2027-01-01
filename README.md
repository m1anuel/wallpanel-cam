# Wallpanel Kamera

Kleine Android-App für das rk3566-Wallpanel. Sie sendet die Frontkamera als
RTSP-Stream und lässt sich über einen MQTT-Schalter in Home Assistant ein- und
ausschalten.

Die Auflösung ist wählbar (1056 × 1296, 792 × 972, 704 × 864, 528 × 648 als
Standard oder 352 × 432), die Bildrate 5, 10, 15 oder 20 Bilder pro Sekunde
(Standard 20). Der Encoder läuft mit 2 Mbit/s.

Das Launcher-Icon ist ein transparenter Einstieg: Er startet den Kameradienst
und übergibt nach zwei Sekunden an Home Assistant. Die MQTT-Daten, Bildrate und
Auflösung öffnest du über die Benachrichtigung „Wallpanel Kamera“. Das Passwort
wird nur auf dem Gerät gespeichert.

## Bauen

Voraussetzungen: OpenJDK 17, Android SDK 34, Gradle 8.9.

```bash
./build.sh
```

## Testen

```bash
./gradlew testDebugUnitTest
```

## Installieren

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```
