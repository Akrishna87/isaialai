package io.github.akrishna87.mymusic.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.PlaylistAdd
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.akrishna87.mymusic.MusicViewModel
import io.github.akrishna87.mymusic.NameRequest
import kotlinx.coroutines.launch

/**
 * Shown while songs are picked (long-press a song, then tap more): what to do with all of them.
 * Back, or ✕, stops picking.
 */
@Composable
fun SelectionBar(vm: MusicViewModel, modifier: Modifier = Modifier) {
    if (!vm.selecting) return
    BackHandler { vm.clearSelection() }
    val songs = vm.selectedSongs
    var more by remember { mutableStateOf(false) }
    Row(
        modifier
            .fillMaxWidth()
            .background(Palette.Elevated2)
            .statusBarsPadding()
            .height(56.dp)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = { vm.clearSelection() }) { Icon(Icons.Rounded.Close, "Stop selecting") }
        Text("${songs.size} selected", fontWeight = FontWeight.SemiBold, fontSize = 17.sp, modifier = Modifier.weight(1f))
        IconButton(onClick = { vm.play(songs, 0, from = "Selected songs"); vm.clearSelection() }) {
            Icon(Icons.Rounded.PlayArrow, "Play selected")
        }
        IconButton(onClick = { vm.enqueueAll(songs, next = true); vm.clearSelection() }) {
            Icon(Icons.Rounded.SkipNext, "Play selected next")
        }
        IconButton(onClick = { vm.playlistPickerFor = songs; vm.clearSelection() }) {
            Icon(Icons.AutoMirrored.Rounded.PlaylistAdd, "Add selected to playlist")
        }
        Box {
            IconButton(onClick = { more = true }) { Icon(Icons.Rounded.MoreVert, "More for selected") }
            DropdownMenu(expanded = more, onDismissRequest = { more = false }) {
                MenuItem("Add to queue", Icons.Rounded.AddToQueue) {
                    more = false; vm.enqueueAll(songs, next = false); vm.clearSelection()
                }
                MenuItem("Add to Liked songs", Icons.Rounded.FavoriteBorder) {
                    more = false
                    val n = vm.playlists.likeAll(songs.map { it.id })
                    vm.say(if (n == 0) "Already in Liked songs" else "Added ${songCount(n)} to Liked songs")
                    vm.clearSelection()
                }
                MenuItem("Set album name…", Icons.Rounded.Album) {
                    more = false
                    val common = songs.groupingBy { it.album }.eachCount().maxByOrNull { it.value }?.key.orEmpty()
                    vm.nameRequest = NameRequest("Album for ${songCount(songs.size)}", common) { vm.setAlbum(songs, it) }
                }
                MenuItem("God songs…", Icons.Rounded.SelfImprovement) { more = false; vm.godPickerFor = songs }
                MenuItem("Hide", Icons.Rounded.VisibilityOff) { more = false; vm.hideSongs(songs); vm.clearSelection() }
                val deletable = songs.filter(vm::canDelete)
                if (deletable.isNotEmpty()) {
                    MenuItem(if (deletable.size == songs.size) "Delete from phone…" else "Delete ${songCount(deletable.size)} from phone…", Icons.Rounded.DeleteOutline) {
                        more = false; vm.deleteRequest = deletable
                    }
                }
            }
        }
    }
}

/** The letter a name is filed under in the A–Z strip: A to Z, or # for numbers, symbols and other scripts. */
fun indexLetter(name: String): Char {
    val c = name.trimStart().firstOrNull { it.isLetterOrDigit() }?.uppercaseChar() ?: return '#'
    return if (c in 'A'..'Z') c else '#'
}

/**
 * The A–Z strip down the right of a long list: tap or slide along it to jump to that letter.
 * [letters] maps each letter to the list position (in [state]) of its first entry.
 */
@Composable
fun AlphabetIndex(state: LazyListState, letters: List<Pair<Char, Int>>, modifier: Modifier = Modifier) {
    if (letters.size < 2) return
    val scope = rememberCoroutineScope()
    var height by remember { mutableIntStateOf(1) }
    var current by remember { mutableStateOf<Char?>(null) }
    fun jump(y: Float) {
        val i = ((y / height) * letters.size).toInt().coerceIn(0, letters.lastIndex)
        val (letter, position) = letters[i]
        if (current != letter) {
            current = letter
            scope.launch { state.scrollToItem(position) }
        }
    }
    Box(modifier) {
        Column(
            Modifier
                .fillMaxHeight()
                .width(28.dp)
                .onSizeChanged { height = it.height.coerceAtLeast(1) }
                .pointerInput(letters) {
                    detectTapGestures(onPress = { o ->
                        jump(o.y)
                        tryAwaitRelease()
                        current = null
                    })
                }
                .pointerInput(letters) {
                    detectVerticalDragGestures(
                        onDragStart = { o -> jump(o.y) },
                        onDragEnd = { current = null },
                        onDragCancel = { current = null },
                    ) { change, _ -> jump(change.position.y) }
                },
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            letters.forEach { (letter, _) ->
                Text(
                    letter.toString(),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (letter == current) MaterialTheme.colorScheme.primary else Palette.SubText,
                )
            }
        }
        // The letter being jumped to, large, beside the strip.
        current?.let { letter ->
            Box(
                Modifier
                    .align(Alignment.Center)
                    .offset(x = (-56).dp)
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
            ) {
                Text(letter.toString(), color = Palette.OnAccent, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** Each letter's first position in a list of names, for [AlphabetIndex]; [offset] is how many items come before the names. */
fun letterPositions(names: List<String>, offset: Int = 0): List<Pair<Char, Int>> {
    val firsts = LinkedHashMap<Char, Int>()
    names.forEachIndexed { i, n -> firsts.putIfAbsent(indexLetter(n), i + offset) }
    return firsts.toList()
}
