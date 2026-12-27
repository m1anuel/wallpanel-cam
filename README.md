# Wallpanel Kamera

Dieses Repository ist der frühere Einzelstand der Kamera-App (bis 2.0). Die
aktuelle Fassung 2.2 liegt im gemeinsamen Projekt
[`m1anuel/wallpanel_led`](https://github.com/m1anuel/wallpanel_led) unter
`cam/` – zusammen mit der LED-App.

Version 2.2. Kleine Android-App für das rk3566-Wallpanel. Sie sendet die
Frontkamera als RTSP-Stream und lässt sich über einen MQTT-Schalter in Home
Assistant ein- und ausschalten.

Die Auflösung ist wählbar (1056 × 1296, 792 × 972, 704 × 864, 528 × 648 als
Standard oder 352 × 432), die Bildrate 5, 10, 15 oder 20 Bilder pro Sekunde
(Standard 20). Der Encoder läuft mit 2 Mbit/s.

Das Launcher-Icon ist ein transparenter Einstieg: Er startet den Kameradienst
und übergibt nach zwei Sekunden an Home Assistant. Die MQTT-Daten, Bildrate und
Auflösung öffnest du über die Benachrichtigung „Wallpanel Kamera“. Das Passwort
wird nur auf dem Gerät gespeichert.

Bauen:

```bash
./build.sh
```

Testen:

```bash
./gradlew testDebugUnitTest
```
