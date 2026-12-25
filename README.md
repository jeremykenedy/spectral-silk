<p align="center">
  <a href="https://github.com/jeremykenedy/spectral-silk#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.e74c02777c58.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.871bac59d948.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.a468e6a8f792.svg"><img src="art/banner-light.3a2cf18fd14c.svg#gh-light-mode-only" alt="Spectral Silk" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/spectral-silk#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.eb1e29f80419.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.12257840fa1a.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.a19704bf53f8.svg"><img src="art/banner-dark.3b5552aad687.svg#gh-dark-mode-only" alt="Spectral Silk" width="800"></picture></a>
</p>

<p align="center">Moving folds of luminous woven threads.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
  <a href="https://github.com/jeremykenedy/spectral-silk/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/spectral-silk/actions/workflows/ci.yml/badge.svg" alt="Build and coverage"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="Apache 2.0"></a>
</p>
<p align="center">
  <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a>
  <a href="https://github.com/jeremykenedy/spectral-silk/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/spectral-silk?label=Star" alt="Star on GitHub"></a>
  <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-GitHub-pink.svg" alt="Sponsor on GitHub"></a>
</p>

[Download Spectral Silk 1.0.0](https://github.com/jeremykenedy/spectral-silk/releases/tag/v1.0.0) and choose **Preview animation** to try it on your TV. If you enjoy it, please star this repository on GitHub.

[![Moving folds of luminous woven threads on Fire TV](art/screenshots/preview-firetv.png)](docs/CONFIGURATION.md)

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What you can do | Guide |
| --- | --- | --- |
| Thread count | Choose fine, woven or dense. | [Scene controls](docs/CONFIGURATION.md) |
| Palette | Switch between violet, glacier and copper. | [Colors](docs/CONFIGURATION.md) |
| Motion and lighting | Change the pace and brightness or randomize the next session. | [Settings](docs/CONFIGURATION.md) |

## Requirements

Android 6.0 (API 23) or newer with OpenGL ES 2.0. The installer needs Python 3 and ADB with an authorized TV connection. See the [device checks](docs/VERIFICATION.md) for measured results.

## Installation

Download [the APK and checksum](https://github.com/jeremykenedy/spectral-silk/releases/tag/v1.0.0). From a checkout of this repository, the guided installer can also download and check the latest release.

```sh
python3 install.py --serial YOUR_TV_IP:5555
```

Open **Spectral Silk** and choose **Preview animation**. Press Back to return. Use your TV's screensaver picker to make Spectral Silk active. Installing it leaves the current screensaver and sleep timer in place.

Repeat the installer command to update without deleting preferences. Select another screensaver before uninstalling with `python3 install.py --serial YOUR_TV_IP:5555 --uninstall`. The installer does not change screensaver selection or TV timers. Uninstalling removes this app's preferences.

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided ADB setup, screensaver installation, launcher choices, TV timers and supported settings protection.

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
```

Use a Toolkit version that lists `spectral-silk`. The install command also updates an existing copy. Select a different screensaver before removal.

```sh
firetv-screensavers --install=spectral-silk --yes
firetv-set-screensaver --set=spectral-silk --yes
firetv-screensavers --uninstall=spectral-silk --yes --force
```

Fire TV UI discovers an installed protected DreamService and opens its app-owned settings. If your download catalog omits Spectral Silk, use the standalone installer above.

## Documentation

- [Controls and screenshots](docs/CONFIGURATION.md)
- [Device checks](docs/VERIFICATION.md)
- [Build and tests](docs/BUILDING.md)
- [Integration guide](docs/INTEGRATION.md)
- [Release notes](docs/v1.0.0.md)

## License

Spectral Silk is licensed under the [Apache License 2.0](LICENSE). See [NOTICE](NOTICE).
