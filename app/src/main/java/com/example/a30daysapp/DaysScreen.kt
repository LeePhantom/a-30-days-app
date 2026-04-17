package com.example.a30daysapp

import android.content.res.Configuration
import android.media.Image
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a30daysapp.model.Day
import com.example.a30daysapp.model.DaysRepository
import com.example.a30daysapp.ui.theme.A30DaysAppTheme

@Composable
fun TopBar() {

}
@Composable
fun DaysDisplayed(days: List<Day>, innerPadding: PaddingValues) {
    LazyColumn(
        contentPadding = innerPadding,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
    ) {
        itemsIndexed(days) { index, day ->
            DayItem(day = day, dayNumber = index + 1)
        }
    }

}

@Composable
fun DayItem(day: Day, dayNumber: Int, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    val density = LocalDensity.current

    Card(
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 400.dp)

    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(dimensionResource(R.dimen.padding_large))
        ) {
            DayTitleRow(day, dayNumber, expanded, onClick = { expanded = !expanded })

            AnimatedVisibility (
                visible = expanded,
                enter = slideInVertically { with(density) { -40.dp.roundToPx() } }
            ) {
                DayDescription(day.descRes)
            }
            DayImage(day.imageRes)
        }
    }
}

@Composable
fun DayTitleRow(
    day: Day,
    dayNumber: Int,
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Day ${dayNumber.toString()} - ${stringResource(day.titleRes)}",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Start,
        )
        Spacer(modifier = Modifier.weight(1f))
        DayItemButton(day.descRes, expanded, onClick = onClick)
    }
}

@Composable
fun DayItemButton(dayDescRes: Int, expanded: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = stringResource(R.string.expand_button_descrition),
            tint = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun DayDescription(dayDescRes: Int) {
    Text(
        text = stringResource(dayDescRes),
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier
            .padding(bottom = dimensionResource(R.dimen.padding_medium))
    )
}

@Composable
fun DayImage(imageRes: Int, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .border(
                BorderStroke(dimensionResource(R.dimen.padding_extra_small), MaterialTheme.colorScheme.primary),
                MaterialTheme.shapes.small
            )
            .padding(dimensionResource(R.dimen.padding_extra_small))
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .height(dimensionResource(R.dimen.image_height)),
            contentScale = ContentScale.Crop
        )
    }
}

@Preview (showBackground = true)
@Composable
fun A30DaysPreview() {
    A30DaysAppTheme {
        DaysApp()
        // DayItem(Day(R.string.title_day_1, R.string.desc_day_1, R.drawable.image_day_1), 1)
    }
}

@Preview (
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun A30DaysPreviewDark() {
    A30DaysAppTheme {
        DaysApp()
        // DayItem(Day(R.string.title_day_1, R.string.desc_day_1, R.drawable.image_day_1), 1)
    }
}