package io.github.akrishna87.mymusic.ui

import android.app.Activity
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import io.github.akrishna87.mymusic.MusicViewModel

/**
 * Deletes the songs a ⋮ menu or a selection asked to (vm.deleteRequest). Android shows its own
 * "Allow Isaialai to delete…?" first; nothing is deleted unless you allow it.
 */
@Composable
fun SongDeleter(vm: MusicViewModel) {
    val context = LocalContext.current
    val deleter = rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { result ->
        val songs = vm.deleteRequest.orEmpty()
        vm.deleteRequest = null
        if (result.resultCode == Activity.RESULT_OK) {
            vm.say(if (songs.size == 1) "Deleted “${songs[0].title}”" else "Deleted ${songCount(songs.size)}")
            songs.forEach { vm.songDeleted(it.id) }
            vm.clearSelection()
            vm.refreshLibrary()
        }
    }
    val songs = vm.deleteRequest
    LaunchedEffect(songs) {
        if (songs.isNullOrEmpty() || Build.VERSION.SDK_INT < 30) return@LaunchedEffect
        try {
            val request = MediaStore.createDeleteRequest(context.contentResolver, songs.map { it.uri })
            deleter.launch(IntentSenderRequest.Builder(request.intentSender).build())
        } catch (e: Exception) {
            vm.deleteRequest = null
            vm.say("Couldn't delete that file")
        }
    }
}
