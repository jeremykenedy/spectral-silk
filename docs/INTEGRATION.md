# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `spectral-silk` |
| Repository | `jeremykenedy/spectral-silk` |
| Package | `com.jeremykenedy.spectralsilk` |
| Dream | `com.jeremykenedy.spectralsilk/.SilkDreamService` |
| Settings | `com.jeremykenedy.spectralsilk/.SettingsActivity` |
| APK | `spectral-silk.apk` |
| Checksum | `spectral-silk.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.spectralsilk.settings/schema` |
| Values | `content://com.jeremykenedy.spectralsilk.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/spectral-silk/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `e5c0b832854cddbeaedd899e373a7a0567399ed387f49ba600a8b88cc3238d7c`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.spectralsilk.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.spectralsilk.settings/settings --bind key:s:palette --bind value:s:glacier
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.spectralsilk/.PreviewActivity`. API 23 is the minimum. The Apache-2.0 release APK has 50085 bytes. Its SHA-256 digest is `f00392b035583efd799e31e712dda1f32dc6b01e885e19e5750b36bbac34007c`.
