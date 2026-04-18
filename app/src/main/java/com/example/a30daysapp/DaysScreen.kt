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
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberTopAppBarState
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
import com.example.a30daysapp.model.MenuRepository
import com.example.a30daysapp.model.TimeEstimation
import com.example.a30daysapp.ui.theme.A30DaysAppTheme

// Top app bar code below
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaysTopBar(scrollBehavior: TopAppBarScrollBehavior, modifier: Modifier = Modifier) {
    var menuExpanded by remember { mutableStateOf(false) }
    val onClickMenu = { menuExpanded = !menuExpanded }
    val onClickLogo = { menuExpanded = !menuExpanded }


    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        title = {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxSize()
                ) {
                    MenuButton(menuExpanded, onClickMenu, modifier)
                    TopBarTitle()
                    LogoButton(onClickLogo, modifier)
                }
                if (menuExpanded) {
                    MenuExpanded()
                }
            }

        },
        scrollBehavior = scrollBehavior,
        modifier = Modifier.padding(bottom = dimensionResource(R.dimen.top_bar_padding),)
    )
}

@Composable
fun MenuButton(menuExpanded: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (menuExpanded) Icons.Filled.Cancel else Icons.Filled.Menu,
            contentDescription = stringResource(R.string.menu_button_content_desc),
            modifier = modifier
        )
    }
}

@Composable
fun TopBarTitle() {
    Text(
        text = stringResource(R.string.top_bar_title)
    )
}

@Composable
fun LogoButton(onClickLogo: () -> Unit, modifier: Modifier = Modifier) {
    IconButton(
        onClick = onClickLogo,
        modifier = modifier
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_stacks),
            contentDescription = null
        )
    }
}

@Composable
fun MenuExpanded() {
    MenuRepository.menuRepository.forEach { item ->
        Text(text = stringResource(item))
    }
}

// Below code for main app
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
            .padding(
                start = dimensionResource(R.dimen.padding_small),
                end = dimensionResource(R.dimen.padding_small),
                bottom = dimensionResource(R.dimen.padding_small)
            )

    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(
                    start = dimensionResource(R.dimen.padding_large),
                    end = dimensionResource(R.dimen.padding_large),
                    bottom = dimensionResource(R.dimen.padding_large)
                )
        ) {
            DayTitleRow(day, dayNumber, expanded, onClick = { expanded = !expanded })

            AnimatedVisibility (
                visible = expanded,
                enter = slideInVertically { with(density) { -40.dp.roundToPx() } }
            ) {
                DayDescription(day)
            }
            DayImage(day.imageRes)
        }
    }
}
// Creates row with day title and expand icon button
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

// Creates expand button and changes icon UI depending whether expanded or not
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

// If description is expanded this text and estimated time is displayed
@Composable
fun DayDescription(day: Day) {
    val timeEstimation = when (day.timeEstimation) {
        TimeEstimation.TIME_SHORT -> "~15 min"
        TimeEstimation.TIME_MEDIUM -> "~30 min"
        else -> ">45 min"
    }

    Column() {
        Text(
            text = stringResource(day.descRes),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier
                .padding(bottom = dimensionResource(R.dimen.padding_medium))
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = dimensionResource(R.dimen.padding_medium))
        ) {
            Icon(
                imageVector = Icons.Filled.Timer,
                contentDescription = stringResource(R.string.estimated_time_icon_desc),
                tint = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = timeEstimation,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

// Generates day image and it's border
@Composable
fun DayImage(imageRes: Int, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .border(
                BorderStroke(
                    dimensionResource(R.dimen.padding_extra_small),
                    MaterialTheme.colorScheme.primary
                ),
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