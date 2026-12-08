# Firmament Helper

A small, open-source Android app that downloads video and audio from web pages and links
using [yt-dlp](https://github.com/yt-dlp/yt-dlp) through the
[youtubedl-android](https://github.com/junkfood02/youtubedl-android) library.

Firmament Helper is a separate app. The Firmament browser opens it with a link when you
choose Download. It can also be opened directly and given a URL.

## Licence

This program is free software: you can redistribute it and/or modify it under the terms
of the GNU General Public License version 3, as published by the Free Software Foundation
(see the LICENSE file). It is distributed WITHOUT ANY WARRANTY.

The wrapper library youtubedl-android is GPL-3.0, which is why this app is GPL-3.0. yt-dlp
itself is released under The Unlicense. Other bundled libraries keep their own licences.

Downloads are for content you have the right to download. You are responsible for
complying with the terms of the site you download from and your local law.

## Build

    ./gradlew assembleRelease

The release build uses the test key in `signing/helper-test.jks` unless you set
`HELPER_KEYSTORE`, `HELPER_KEYSTORE_PASSWORD`, `HELPER_KEY_ALIAS` and `HELPER_KEY_PASSWORD`.

## Contact

Mike Fougnie · michaelfougnie@gmail.com
