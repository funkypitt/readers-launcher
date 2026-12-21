package com.freedomfighter.readerslauncher.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.freedomfighter.readerslauncher.App
import com.freedomfighter.readerslauncher.R
import com.freedomfighter.readerslauncher.data.AppTile
import com.freedomfighter.readerslauncher.data.AppWidgetTile
import com.freedomfighter.readerslauncher.data.CalendarTile
import com.freedomfighter.readerslauncher.data.CategoryTile
import com.freedomfighter.readerslauncher.data.ClockTile
import com.freedomfighter.readerslauncher.data.TasksTile
import com.freedomfighter.readerslauncher.data.Tile
import com.freedomfighter.readerslauncher.data.WeatherTile
import com.freedomfighter.readerslauncher.data.WordTile
import com.freedomfighter.readerslauncher.data.PoemTile
import com.freedomfighter.readerslauncher.data.BookTile
import com.freedomfighter.readerslauncher.data.NotesTile
import com.freedomfighter.readerslauncher.data.MindfulTile
import com.freedomfighter.readerslauncher.data.RecorderTile
import com.freedomfighter.readerslauncher.data.FoodTile
import com.freedomfighter.readerslauncher.data.NightTile
import com.freedomfighter.readerslauncher.data.AttentionTile
import com.freedomfighter.readerslauncher.data.ListenTile

/** Drag tiles to reorder the home column. Widgets are shown by name here. */
@Composable
fun ArrangeScreen(nav: Nav, app: App) {
    val home by app.store.state.collectAsState()
    BackHandler { nav.pop() }
    val names = mapOf(
        "clock" to stringResource(R.string.widget_clock),
        "weather" to stringResource(R.string.widget_weather),
        "calendar" to stringResource(R.string.widget_calendar),
        "tasks" to stringResource(R.string.widget_tasks),
        "word" to stringResource(R.string.widget_word),
        "poem" to stringResource(R.string.widget_poem),
        "book" to stringResource(R.string.widget_book),
        "notes" to stringResource(R.string.widget_notes),
        "mindful" to stringResource(R.string.widget_mindful),
        "recorder" to stringResource(R.string.widget_recorder),
        "food" to stringResource(R.string.widget_food),
        "night" to stringResource(R.string.widget_night),
        "attention" to stringResource(R.string.widget_attention),
        "listen" to stringResource(R.string.widget_listen)
    )
    fun label(t: Tile): String = when (t) {
        is AppTile -> home.labelFor(app, t.app)
        is CategoryTile -> t.name
        is ClockTile -> "— " + names["clock"]
        is WordTile -> "— " + names["word"]
        is PoemTile -> "— " + names["poem"]
        is BookTile -> "— " + names["book"]
        is NotesTile -> "— " + names["notes"]
        is MindfulTile -> "— " + names["mindful"]
        is RecorderTile -> "— " + names["recorder"]
        is FoodTile -> "— " + names["food"]
        is NightTile -> "— " + names["night"]
        is AttentionTile -> "— " + names["attention"]
        is ListenTile -> "— " + names["listen"]
        is WeatherTile -> "— " + names["weather"]
        is CalendarTile -> "— " + names["calendar"]
        is TasksTile -> "— " + names["tasks"] + " · " + t.listTitle
        is AppWidgetTile -> "— " + t.label
    }
    Page {
        Column(Modifier.fillMaxSize()) {
            ScreenTitle(stringResource(R.string.menu_arrange), onBack = { nav.pop() })
            val page by app.store.currentPage.collectAsState()
            val tiles = home.page(page)
            if (home.pageCount > 1) TextRow(stringResource(R.string.page_n_of_m, page + 1, home.pageCount), secondary = stringResource(R.string.page_tap_next), size = LocalTypo.current.title) {
                app.store.setPage((page + 1) % home.pageCount)
            }
            val used = tiles.sumOf { tileCells(it) }
            if (app.pageCells > 0) Small(stringResource(R.string.arrange_fill, used, app.pageCells), Modifier.padding(horizontal = rowPadH).padding(top = 8.dp))
            Small(stringResource(R.string.arrange_hint), Modifier.padding(horizontal = rowPadH, vertical = 10.dp))
            ReorderableList(
                items = tiles,
                key = { it.id },
                label = { label(it) },
                onReorder = { app.store.update { s -> s.withPage(page, it) } },
                modifier = Modifier.weight(1f)
            )
        }
    }
}
