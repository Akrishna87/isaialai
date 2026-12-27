# 🎧 Isaialai (இசையலை) for Android

*Isaialai* means "music wave" in Tamil: **isai** (music) + **alai** (wave).
The app was first called "My Music". Its internal ID is unchanged, so new
builds install over the old one and keep your playlists and settings.

A native Android music player that plays the songs already saved on your
phone **straight from storage**. There's nothing to pick or import and no
copies, uploads, ads or account. (It goes online only when you tap
**Check for updates** in Settings, or cast to a TV on your Wi-Fi.) New songs
you download show up by
themselves.

## Installing it

1. On your Android phone, open the
   [latest build](https://github.com/Akrishna87/isaialai/releases/tag/music-player-latest)
   and tap **Isaialai.apk** to download it. The same file is also there as
   `MyMusic.apk`, so older links keep working.
2. Open the downloaded file. Android will ask you to allow installing apps
   from your browser (or Files app). Allow it, then tap **Install**.
   Google Play Protect may warn that it doesn't recognise the app, because
   it isn't from the Play Store. Tap **More details → Install anyway**.
3. Open **Isaialai** and tap **Allow access to music**.

To update, open **Settings → App updates → Check for updates**, or install a
newer `Isaialai.apk` the same way. It installs over the
old one and keeps your playlists.

## Features

A one-line-per-feature list, ready to share, is in [FEATURES.md](FEATURES.md).

- **Home · Search · Library** along the bottom, with a mini player above
  them tinted in the current song's cover colour.
- **Home** greets you by time of day and has quick tiles (Liked songs,
  Shuffle all, recent albums), plus rows for **Jump back in** (recently
  played), **Recently added**, **Your artists**, **On repeat** (most played)
  and **Rediscover** (a different handful of albums each day).
- **Search** matches songs, artists, albums and folders as you type. With an
  empty search box it shows colourful browse tiles for your top artists,
  folders and albums.
  Tap 🎤 in the search box to **search by voice** (Android's own voice typing
  listens; Isaialai never uses the microphone itself). Search forgives
  spelling, so "ilayaraja", "Ilaiyaraaja", "thalapathy" / "Talapathi" and "AR
  Rahman" / "A.R. Rahman" all find the same songs, typed or spoken.
- **Select several songs**: long-press a song, then tap more. The bar at the
  top plays them, plays them next, adds them to a playlist, or (⋮) adds them
  to the queue or Liked songs, hides them or deletes them. Back or ✕ stops.
- **A–Z strip**: long Songs, Artists and Music director lists have a strip of
  letters down the right; tap or slide on it to jump to a letter.
- **Hide songs and folders**: a song's ⋮ → **Hide song**, or the hide button
  on a folder's page, keeps voice notes, recordings or any song out of your
  library, search, shuffle, mixes, autoplay and Android Auto. Nothing is
  deleted. Settings → **Hidden songs and folders** shows them again. Hidden
  folders are in the backup.
- **God songs**: a Library tab that finds devotional songs by their names,
  albums and folders and sorts them by god: Shiva, Murugan, Vinayagar, Amman,
  Perumal, Ayyappan, Hanuman, Sai Baba, Jesus, Allah, and Other. A song's ⋮ →
  **God songs…** moves it to another god or takes it out; select many to sort
  them at once.
- **One album per album**: names that download sites decorate differently
  ("Shivam", "Shivam (2004)", "Shivam [StarMusiQ.Top]", "Shivam - site.com")
  show as one album. To join any others, select the songs → ⋮ → **Set album name…**.
- **Your Library** has filter chips for Songs, Albums, Artists, Composers,
  Folders and Playlists. The ⋮ menu has **Your cuts** (songs you cut) and
  **Find duplicate songs**. A song's ⋮ menu has **Delete from phone…**
  (Android asks you to confirm; Android 11 and later, songs in the phone's
  library). On the full player it's near the top of ⋮, for the song playing:
  the music goes straight on to the next song, and the deleted one leaves the
  queue.
- **Music directors** (Composers): Tamil and other film songs list the
  singers as the artist, so this groups songs by the Composer tag instead
  (Ilaiyaraaja, A.R. Rahman, Anirudh…). Each music director's page shows
  their movies and albums, newest first, then all their songs. A song's ⋮
  menu has **Go to music director**, and Search finds them too.
- **Instant mix**: a song's ⋮ menu → **Instant mix** plays that song, then
  songs like it: same singers or music director, the same movie and era,
  songs you keep in the same playlists, with your liked and most played songs
  ranked higher and ones you just heard pushed back. It mixes it up so it
  isn't one movie after another. The ✦ button on an album, artist, music
  director or playlist page makes a mix around all of its songs, and Home's
  **Mixes for you** has ready-made ones (a Daily mix from what you've been
  playing, and mixes for your top artists and music directors). All worked
  out on the phone; no internet.
- **Similar artists** at the bottom of each artist page: singers who sang in
  the same movies or for the same music directors, duet partners, and artists
  you keep in the same playlists.
- **Autoplay** (Settings → Playback, off unless you turn it on): when the last
  song in the queue starts, songs like the last few you played are added after
  it, so the music keeps going (not while repeat is on).
- **Your recap** (Home, or Library ⋮ → Your recap): how much you listened
  this month, last month, this year or ever; your top songs, artists, music
  directors and movies; the days and time of day you listen most; and a button
  to play your top songs. Every song played for at least 30 seconds (or half
  of a short one) counts, including with the app closed. It's kept on the
  phone and included in the backup.
- **Make it yours** (Settings): pick an **accent colour** (coral, rose, red,
  amber, green, teal, blue or violet), switch Home's rows on or off and put
  them in any order, and choose whether the app opens on Home, Search or
  Library.
- **Smart playlists** under Playlists fill themselves: **Most played**,
  **Recently added** (last 30 days), **Not played in a while** (played
  before, but not in 2 months) and **Never played**.
- **Duplicate finder**: lists songs saved more than once (same title and
  artist, about the same length), e.g. from both WhatsApp and Telegram. Play
  each copy to check it, then delete the extra one. Android asks you to
  confirm each delete. Deleting works on Android 11 and later, for songs in
  the phone's music library.
- **Album, artist and playlist pages** show a big cover over a background
  coloured from the artwork, a round Play button, Shuffle, numbered album
  tracks and the total length.
- **Full player** with a background tinted by the cover, a cover that eases
  back when paused, a slim seek bar, a ♥ like button and "Playing from …".
- **Equaliser**: tap the sliders icon on the full player or on Home. Turn it on,
  pick one of the phone's presets (Normal, Pop, Rock, Jazz…) or drag each band
  on the curve. There's also a **Bass boost** slider where the phone supports
  it. Settings are remembered and apply straight away, even in the background.
  Some phones don't let apps use their equaliser; the screen says so if yours
  doesn't.
- **Sleep timer**: tap the moon on the full player. Choose 15, 30 or 45
  minutes, 1 hour, or the end of the current song. The music fades out
  gently, and the time left shows next to the moon.
- **Lyrics**: tap the lyrics button on the full player. Timed lyrics from an
  `.lrc` file scroll along with the song and light up line by line; tap a
  line to jump there. Isaialai reads lyrics saved inside the song file, or an
  `.lrc` file with the same name in the same folder. Android only lets apps
  read `.lrc` files in folders you've added (Library → Folders → Add a folder).
- **Reorder playlists**: on any of your playlists (and Liked songs), drag a
  song by its ≡ handle to a new place; the list scrolls if you drag near the
  top or bottom. A song's ⋮ menu also has **Move to top** and **Move to
  bottom**. The new order is saved straight away.
- **Edit Up next**: on the full player's Up next list, drag a song by its ≡
  handle to move it, or swipe it left to take it out of the queue. This works
  with shuffle on too.
- **Speed and pitch**: tap **1×** on the full player. Pick 0.75× to 2×, or
  slide to any speed in between, without changing the key. Pitch moves the
  key up or down by up to 6 semitones (handy for singing along) without
  changing the speed. Both stay until you tap Reset.
- **Jump back or forward 10 seconds**: tap ⏪10 or ⏩10 under the seek bar on
  the full player, or double-tap the left or right half of the cover. The
  same buttons are on the lock-screen player, and in the notification and
  lock-screen controls (under ⋮ or the extra buttons, depending on the phone).
- **Settings** (gear on Home, or Library ⋮ → Settings):
  - **Appearance**: Dark, Light, or Match phone. On Android 12 and later,
    **Colours from your wallpaper** uses your phone's Material You colours for
    buttons and highlights. The full player always stays dark, tinted by the
    cover.
  - **Player on the lock screen** (on unless you turn it off): lock your
    phone while Isaialai is open and waking it shows a full-screen player with
    the album art, without unlocking. Tap ♥ there to like the song. Only the player shows there; your
    library and settings need unlocking. (Android doesn't let apps put
    themselves on the lock screen from the background, so this works when
    Isaialai was open. The phone's own lock-screen controls work any time.)
  - **Crossfade**: blend each song into the next over 1–12 seconds, with no
    silence in between. The next song starts early on a second player and
    fades in while the current one fades out. The equaliser applies to both.
  - **Even volume**: turns loud songs down and quiet ones up (by up to 12 dB
    down or 6 dB up), so you don't have to reach for the volume between
    songs. Each song's loudness is measured the first time it plays (a few
    seconds from eight places across it) and remembered. Turning up uses
    Android's loudness enhancer, which keeps loud parts from distorting.
    Settings shows how much the current song was changed.
  - **Backup & restore**: see below.
- **Backup, and moving to a new phone** (Settings → Backup & restore). No
  internet or account involved; it's all files on your phone:
  - **Automatic backup** (on unless you turn it off) keeps a folder called
    `Isaialai` in **Download**, updated a few seconds after anything changes:
    - `Isaialai backup.json`: your playlists, liked songs, play counts and
      history, song edits and settings (theme, equaliser, crossfade, volume
      boost…), in one readable file.
    - `Playlists/…m3u`: each playlist (and Liked songs) as a standard .m3u
      playlist file, which other music apps such as VLC or Poweramp can open
      too.
    Songs are written by where the file is and what it's called (path, title,
    artist, length), not by the phone's internal number for them, so they
    can be found again on another phone.
  - **New phone, or reinstalling**: copy the `Isaialai` folder (and your
    music) to the new phone with any file manager, a USB cable or Nearby
    Share. Install Isaialai, then Settings → **Restore from backup** →
    choose the `Isaialai` folder → **Use this folder** → **Allow**. You see
    what's in the backup and how many songs aren't on the phone, before
    anything changes. Restoring only adds: nothing on the phone is deleted,
    and restoring again later (after copying more music) fills in the rest.
    Backups then carry on in that same folder.
  - **Move all your songs in one zip**: **Pack all songs into a zip…** puts
    every song in one .zip file, each in its own folder (`Music/Hindi/…`),
    together with a fresh backup of your playlists, liked songs and settings.
    It shows how big the zip will be and how much space is free first (songs
    are already compressed, so the zip is about as big as the songs); save it
    to Download, a memory card or a USB drive. On the new phone, **Unpack
    songs from a zip…** puts each song back in its folder (songs already there
    are skipped, so unpacking again after stopping just adds the rest), then
    offers to restore the playlists from the backup inside. Keep Isaialai
    open while it runs; the screen stays on.
  - **Import a playlist file (.m3u)**: add a playlist made by another app,
    or one sent to you. Songs are found by their path (in any style: phone,
    memory card, even a computer's `C:\Music\…`), then by file name, then by
    title and artist. You can also choose a folder of .m3u files under
    Restore from backup.
  - **Save as playlist file**: the ⤓ button on any playlist (or Liked songs)
    saves it as a .m3u file wherever you choose, e.g. to send on WhatsApp.
- **Movies, even for downloaded songs**: many downloaded songs have no album
  saved in them, and Android then calls their album after the folder
  ("Download"). Isaialai doesn't group those into a made-up album. It reads
  the movie from titles like "Arabic Kuthu (From "Beast")", and you can set it
  yourself in Edit song details. On Home, **Jump back in** opens the movie for
  songs that have one and plays the song itself for songs that don't.
- **Change cover art**: a song's ⋮ menu → **Change cover art…**, or the
  picture button on an album page, works whether or not the song already
  has art. Pick any picture from your phone for just that song or the whole
  album or movie. Isaialai keeps its own copy, and the song files aren't
  changed. The cover shows everywhere: lists, the player, the notification,
  the lock screen and the widget. **Use the cover from the file** undoes it.
- **Continue where you left off**: songs pick up where you stopped them. In
  Settings choose Long tracks (10 minutes or more: talks, concerts,
  podcasts; the default), All songs, or Off. Home shows a **Continue
  listening** row with how much is left. Tap ⏮ to start a song over.
- **Cut a song**: a song's ⋮ menu → **Cut song…**. Drag the two handles or
  type the start and end times (for example 0:10 to 0:25), nudge them by 5
  seconds, and tap **Play this part** to check it. Then save it as a new song
  in Music/Isaialai cuts, which opens right after saving (and any time from
  Library ⋮ → **Your cuts**). The original isn't changed.
- **Make any song your ringtone**: ⋮ → **Set as ringtone…**. It starts as
  the first 30 seconds; pick the part you want and choose phone ringtone,
  notification sound or alarm sound. The first time, Android asks you to
  turn on "Allow modifying system settings" for Isaialai. After that it's
  one tap. Ringtones are saved in your phone's Ringtones (or Notifications,
  Alarms) folder, so they also show up in Settings → Sound.
- **Edit song details**: a song's ⋮ menu → **Edit song details…** to fix
  its title, artist, album or movie, music director or year. Edits are kept
  in Isaialai (the song file isn't changed, so other apps still see the
  original), and **Undo my changes** puts the file's details back.
- **Volume boost** (like VLC's audio boost): tap the speaker on the full
  player, or find it in Settings. Choose up to 200% to make quiet songs or a
  weak phone speaker louder than the phone's maximum. It uses Android's
  loudness enhancer, which keeps loud parts from distorting. It works with
  Even volume and the equaliser, and stays on until you turn it off.
- **Swipe gestures**:
  - On the mini player: swipe left for the next song, right for the previous one.
  - On the full player: swipe the cover to change song, double-tap its left or
    right half to jump 10 seconds, and swipe down to close.
- **Android Auto**: Isaialai shows up in Android Auto (and cars with Android
  built in). Browse Recently played, Liked songs, Playlists, Albums & movies,
  Artists, Music directors or All songs on the car's screen; picking a song
  plays the rest of that list after it. Voice requests ("play Ilaiyaraaja on
  Isaialai") play the songs that match. Android Auto only lists apps from
  the Play Store unless you turn on *Unknown sources* in Android Auto's
  developer settings (open Android Auto settings, tap *Version* ten times,
  then ⋮ → Developer settings → Unknown sources).
- **Cast to your TV**: on the full player, tap the cast button (top right) and
  pick your TV. It works with Chromecast, Google TV, Android TV and TVs with
  Chromecast built in, on the same Wi-Fi as the phone. The music carries on
  on the TV from the same song and place, and the phone, notification, lock
  screen and widget become its remote (play, pause, skip, ⏪ 10 / ⏩ 10,
  seek, Up next, sleep timer). Tap the button again → **Stop casting**, and
  it carries on from the same place on the phone, paused. The songs go
  straight from the phone to the TV over your Wi-Fi (nothing is uploaded);
  the TV opens Google's standard media receiver to play them, so it needs
  internet. The TV has no shuffle mode, so shuffling while casting shuffles
  the list itself. The equaliser, volume boost, even volume, crossfade and
  autoplay are the phone's own sound effects, so they don't apply on the TV.
  Samsung and LG TVs without Chromecast built in aren't supported yet.
- **Home-screen widget**: long-press your home screen → Widgets → Isaialai.
  It shows the cover, title and artist with ⏮ ⏯ ⏭, works when the app is
  closed, and opens the app when you tap it.
- **Liked songs**: tap ♥ on the mini player or the full player, or use any
  song's ⋮ menu. Liked songs is a playlist at the top of your Library and on
  Home.
- **Liked albums**: tap ♥ on an album or movie page. Liked albums come first
  in Library → Albums (with a **Liked albums** filter), get their own **Your
  albums** row on Home, and are in the backup. Liking an album doesn't like
  each of its songs.
- **Folders** works like a file manager. Start at the top (Music, Download,
  SD card…) and tap into subfolders. Every folder has **Play** and
  **Shuffle**, which include everything inside it.
- **Missing songs? Add a folder.** Some apps (Telegram, many downloaders)
  put a hidden `.nomedia` file in their folders, which makes Android's music
  library skip them. Tap **Add a folder** at the bottom of the Folders tab
  and pick the folder. Isaialai then reads it directly, and remembers it.
  Remove it with the ✕ next to its name.
- Every song on the phone is listed, including ones Android marks as "not
  music" (for example in Podcasts or Audiobooks folders). Ringtones,
  alarms, notification sounds, call recordings and clips under 10 seconds
  are left out.
- **Background playback** with a media notification, lock-screen controls,
  and Bluetooth/headphone/car buttons. It pauses when headphones are
  unplugged or a call comes in.
- **Shuffle**, **repeat** (all / one), and a song's ⋮ menu for **Play next**,
  **Add to queue** and **Add to playlist**. The ☰ button on the full player
  shows **Up next**, and you can tap any song there to jump to it.
- **Picks up where you left off**: same queue, same song, same position, even
  after the phone restarts. Pressing play on headphones or in the car while the
  app is closed resumes it.
- Cover art comes from the songs themselves. Songs without art get their own
  colour gradient, based on the album. The app is always dark.
- **Rescan** (↻ on Home) if songs you've just copied don't show up yet.
  Usually they appear on their own within a few seconds.

Plays whatever Android can: MP3, M4A/AAC, FLAC, Ogg/Opus, WAV and more.
Requires Android 8.0 or newer.

## How it's built

- Kotlin, Jetpack Compose (Material 3) for the screens.
- [Media3](https://developer.android.com/media/media3) ExoPlayer +
  `MediaSessionService` for playback, the notification and lock screen.
- Songs come from Android's MediaStore (`MusicRepository` in `Library.kt`), so
  the app reads files in place; it only needs the "Music and audio"
  permission.
- Playlists and the saved queue are stored in the app's SharedPreferences,
  and copied to `Download/Isaialai` as a backup (`Backup.kt`, `BackupStorage.kt`,
  `Restore.kt`).

| File | What's in it |
| --- | --- |
| `Library.kt` | Song model, the MediaStore scan, album/artist grouping, the folder tree |
| `AddedFolders.kt` | Folders added with the folder picker: reading them directly, tag cache |
| `PlaybackService.kt` | The player, media notification, queue/shuffle handling, resume |
| `MusicViewModel.kt` | Connects the screens to the player and library |
| `ui/App.kt` | Permission screen, bottom tabs, mini player, screen switching |
| `ui/HomeScreen.kt`, `ui/SearchScreen.kt`, `ui/LibraryScreen.kt` | The three tabs (Library includes the folder tree and "Add a folder") |
| `ui/DetailScreen.kt` | Album, artist, playlist and folder pages |
| `ui/NowPlaying.kt` | Full-screen player and Up next |
| `ui/ArtColors.kt` | Picks each cover's colour (androidx.palette) for the tinted backgrounds |
| `ui/EqualizerScreen.kt`, `Effects.kt` | Equaliser screen and its settings; `PlaybackService` owns the effects and the sleep timer |
| `PlayerWidget.kt` | Home-screen widget and its buttons |
| `Cast.kt`, `CastServer.kt`, `ui/CastDialog.kt` | Casting: finding TVs, handing the queue to the TV and back, and the small Wi-Fi-only server the TV reads songs from |
| `ci/icon/gen.py` | Generates the launcher icon (the vibing listener, plus the themed one-colour version) as vector drawables |

## Ideas for later

Features discussed and put on hold (a music jam with friends, and downloading
songs from a website) are written up in [IDEAS.md](IDEAS.md), with what needs
deciding before building them.

## Building

GitHub Actions builds it (`.github/workflows/music-player-apk.yml`) on every
push that touches this folder:

1. **build**: `./gradlew assembleRelease` (needs JDK 17 and the Android SDK),
   then signs the APK with Isaialai's private key (see [SECURITY.md](SECURITY.md)).
2. **smoke-test**: first checks the APK installs as an update over a build
   signed with the old key, and that an APK signed with only the old public
   key can't replace it. Then installs the APK on an Android 14 emulator, copies test
   songs onto it, and checks that the app lists them (including one Android
   marks as "not music"), plays them, opens the full player, responds to the
   media "next" button and keeps playing in the background. It also browses
   into subfolders, adds a hidden `.nomedia` folder through Android's folder
   picker, and plays a song from it. Screenshots are saved with the build.
3. **publish**: replaces the `music-player-latest` release with the new APK
   and the screenshots.

To build locally instead, open this folder in Android Studio, or run
`./gradlew assembleRelease` with `ANDROID_HOME` pointing at an Android SDK.

### About the signing key

Early builds were signed with `signing/sideload.keystore`, a key whose password
is public, so anyone could have made an APK that installs over Isaialai. Builds
are now signed with a private key kept encrypted in `signing/release.keystore.gpg`,
using Android's key rotation so phones with an older build update without
uninstalling. [SECURITY.md](SECURITY.md) has the details and the one-time setup.
Only install builds from this repository's releases.
