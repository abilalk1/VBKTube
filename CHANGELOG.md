# Changelog

## v1.0.1

### Fixes
- Instagram: carousel posts and reels that could not be found without logging in are now detected, including every slide of a carousel.
- Instagram: "Share" links (`/share/...`) and links redirected to the login page now resolve to the real post.
- Downloads: if a media link has expired by the time a download starts or is retried, VBKTube analyzes the post again and downloads with a fresh link.
- Instagram carousel videos keep their original sound; post music is only added to silent clips.
- Built-in browser: embedded videos, audio and iframes (YouTube, Vimeo and others) are detected earlier and on pages that change without reloading.
- Clearer message when an Instagram post is private, deleted or temporarily rate-limited.

## v1.0.0

First public release.

### Features
- Paste a link and download video, audio or images, with quality and format selection or one-tap quick download.
- YouTube, Instagram, TikTok, X/Twitter, Reddit, Facebook, Vimeo and 1000+ sites via yt-dlp.
- Multi-select for carousels, galleries and story sets.
- Built-in browser with ad blocking and a media detector.
- Share a link from any app and download from a small pop-up panel, without opening VBKTube.
- Download manager with background downloads, progress notifications, cancel, retry and a built-in player.
- English and Turkish, dark and light themes.
- First-run disclaimer and in-app update check against GitHub Releases.

### Fixes
- Fixed an untranslated format subtitle in English mode and a clipped "Quick Download" button.
