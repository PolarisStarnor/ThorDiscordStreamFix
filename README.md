# Vector Module to fix Discord Streaming on the AYN Thor
Just a brief fix for myself that I'm throwing on the internet. For the curious, it basically just intercepts `org.webrtc.ScreenCapturerAndroid` in order to output a resolution-corrected stream. I don't know the details super deeply but it works. Probably works for other dualscreen devices, but you should know that it's hardcoded to try for 1920x1080 in case that's not what you're working with.

### Requirements 
- [Magisk](https://github.com/topjohnwu/magisk) on a rooted android device.
- [Neozygisk](https://github.com/JingMatrix/NeoZygisk)
- [Vector](https://github.com/JingMatrix/Vector)
### Setup
1. Compile the code (or download the release if/when I set that up)
2. Install it onto your device
3. Open vector, go to "Modules," and tap "Thor Discord Stream Fix"
4. Scroll down to select discord (or whatever other service this may be relevant for)
5. Turn on the module
