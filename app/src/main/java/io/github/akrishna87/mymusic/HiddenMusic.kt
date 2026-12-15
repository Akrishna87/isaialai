package io.github.akrishna87.mymusic

import android.content.Context
import org.json.JSONArray

/**
 * Songs and folders you've hidden (WhatsApp voice notes, call recordings…). Hidden ones stay on
 * the phone but are left out of your library, search, shuffle, mixes, autoplay and Android Auto.
 * Settings → Hidden songs and folders shows them again.
 */
object HiddenMusic {
    /** Folder paths as songs show them (e.g. "WhatsApp/Media/WhatsApp Voice Notes"); in the backup. */
    const val KEY_FOLDERS = "hiddenFolders"
    /** Song ids; this phone's own, so not in the backup. */
    const val KEY_SONGS = "hiddenSongs"

    class Hidden(val folders: Set<String>, val songs: Set<String>) {
        val isEmpty: Boolean get() = folders.isEmpty() && songs.isEmpty()

        fun hides(song: Song): Boolean = song.id in songs || folders.any { inFolder(song.folder, it) }
    }

    /** Whether [folder] is [hidden] or inside it ("Music/A" is inside "Music", "Music2" isn't). */
    fun inFolder(folder: String, hidden: String): Boolean =
        folder.equals(hidden, ignoreCase = true) || folder.startsWith("$hidden/", ignoreCase = true)

    private fun prefs(context: Context) = context.getSharedPreferences("ui", Context.MODE_PRIVATE)

    fun load(context: Context): Hidden {
        val p = prefs(context)
        return Hidden(read(p.getString(KEY_FOLDERS, null)), read(p.getString(KEY_SONGS, null)))
    }

    fun save(context: Context, hidden: Hidden) {
        prefs(context).edit()
            .putString(KEY_FOLDERS, JSONArray(hidden.folders.sorted()).toString())
            .putString(KEY_SONGS, JSONArray(hidden.songs.sorted()).toString())
            .apply()
    }

    private fun read(json: String?): Set<String> = try {
        val a = JSONArray(json ?: "[]")
        List(a.length()) { a.getString(it) }.filter { it.isNotBlank() }.toSet()
    } catch (e: Exception) {
        emptySet()
    }
}
