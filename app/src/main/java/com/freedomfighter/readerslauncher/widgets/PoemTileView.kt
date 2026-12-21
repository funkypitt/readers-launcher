package com.freedomfighter.readerslauncher.widgets

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.freedomfighter.readerslauncher.R
import com.freedomfighter.readerslauncher.ui.LocalColors
import com.freedomfighter.readerslauncher.ui.Small
import com.freedomfighter.readerslauncher.ui.T
import com.freedomfighter.readerslauncher.ui.rowPadH
import com.freedomfighter.readerslauncher.ui.rowPadV
import com.freedomfighter.readerslauncher.ui.widgetTwoLineHeight
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate

/** Today's public-domain poem from Reader's Poems (`content://com.freedomfighter.readerspoems/today`). */
object ReadersPoems {
    const val PACKAGE = "com.freedomfighter.readerspoems"
    private const val EXTRA_TODAY = "com.freedomfighter.readerspoems.EXTRA_TODAY"
    val URI: Uri = Uri.parse("content://$PACKAGE/today")

    data class TodayPoem(val title: String, val author: String)

    fun isInstalled(context: Context): Boolean =
        runCatching { context.packageManager.getPackageInfo(PACKAGE, 0) }.isSuccess

    fun today(context: Context): TodayPoem? = runCatching {
        context.contentResolver.query(URI, null, null, null, null)?.use { c ->
            if (!c.moveToFirst()) null
            else TodayPoem(
                title = c.getString(c.getColumnIndexOrThrow("title")) ?: "",
                author = c.getString(c.getColumnIndexOrThrow("author")) ?: "",
            )
        }
    }.getOrNull()

    fun open(context: Context) {
        val intent = if (isInstalled(context)) {
            Intent()
                .setClassName(PACKAGE, "$PACKAGE.MainActivity")
                .putExtra(EXTRA_TODAY, true)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        } else {
            Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/funkypitt/readers-poems"))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
    }
}

/**
 * The poem-of-the-day tile: today's poem title on the first line, its author dimmed below;
 * tapping opens Reader's Poems directly on today's poem.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PoemTileView(onLongPress: () -> Unit) {
    val context = LocalContext.current
    val colors = LocalColors.current
    val installed = ReadersPoems.isInstalled(context)
    val generation = rememberProviderGeneration(ReadersPoems.URI)
    val now = rememberNow()
    val day = LocalDate.now().toString()
    val lifecycleOwner = LocalLifecycleOwner.current
    var resumed by remember { mutableIntStateOf(0) }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, e -> if (e == Lifecycle.Event.ON_RESUME) resumed++ }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val poem by produceState<ReadersPoems.TodayPoem?>(null, installed, generation, resumed, day, now / (10 * 60_000)) {
        value = withContext(Dispatchers.IO) { ReadersPoems.today(context) }
    }
    Column(
        Modifier
            .fillMaxWidth()
            .height(widgetTwoLineHeight())
            .combinedClickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = { ReadersPoems.open(context) },
                onLongClick = onLongPress,
            )
            .padding(horizontal = rowPadH, vertical = rowPadV),
        verticalArrangement = Arrangement.Center,
    ) {
        val p = poem
        when {
            !installed -> {
                T("Reader\u2019s Poems", maxLines = 1, color = colors.dim)
                Small(stringResource(R.string.widget_poem), maxLines = 1)
            }
            p == null -> {
                T("…", maxLines = 1, color = colors.dim)
                Small(stringResource(R.string.widget_poem), maxLines = 1)
            }
            else -> {
                T(p.title, maxLines = 1)
                Small(p.author, maxLines = 1)
            }
        }
    }
}
