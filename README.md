# Wall Panel Camera Streamer

A small mobile app that streams a wall panel's front camera as an RTSP feed and can be switched
on and off through an MQTT switch, for example from a home automation system.

## Behavior

- No launcher icon; settings open from the ongoing notification.
- Configure the MQTT broker connection and choose the frame rate: 5, 10, 15, or 20 frames per
  second (default: 20).
- Credentials are stored only on the device.
- Saving settings reconnects the camera; if a stream is active, it restarts with the new frame
  rate.

## Build

A build wrapper is included. Use a compatible Java toolchain and platform SDK, then run the
build script to produce a debug package.
