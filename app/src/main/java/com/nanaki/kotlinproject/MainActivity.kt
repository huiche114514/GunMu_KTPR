package com.nanaki.kotlinproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nanaki.kotlinproject.screen.HomeScreen
import com.nanaki.kotlinproject.screen.InfoScreen
import com.nanaki.kotlinproject.screen.SettingsScreen
import com.nanaki.kotlinproject.ui.theme.KotlinProjectTheme

enum class Page { Settings, Home, Info }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinProjectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    MainLayout()
                }
            }
        }
    }
}

@Composable
fun MainLayout() {

    var selectedPage by rememberSaveable { mutableStateOf(Page.Home) }

    Scaffold(
        topBar = { TopBarLayout(selectedPage) },
        bottomBar = { BottomBarLayout(selectedPage) { selectedPage = it } }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedPage) {
                Page.Settings -> SettingsScreen()
                Page.Home -> HomeScreen()
                Page.Info -> InfoScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarLayout(selectedPage: Page) {
    TopAppBar(
        title = {
            Text(
                text = when (selectedPage) {
                    Page.Settings -> stringResource(R.string.Settings)
                    Page.Home -> stringResource(R.string.Home)
                    Page.Info -> stringResource(R.string.Info)
                }
            )
        }
    )
}

@Composable
fun BottomBarLayout(
    selectedPage: Page,
    onItemSelected: (Page) -> Unit
) {
    NavigationBar {

        NavigationBarItem(
            selected = selectedPage == Page.Settings,
            onClick = { onItemSelected(Page.Settings) },
            icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
            label = { Text(stringResource(R.string.Settings)) }
        )

        NavigationBarItem(
            selected = selectedPage == Page.Home,
            onClick = { onItemSelected(Page.Home) },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text(stringResource(R.string.Home)) }
        )

        NavigationBarItem(
            selected = selectedPage == Page.Info,
            onClick = { onItemSelected(Page.Info) },
            icon = { Icon(Icons.Default.Info, contentDescription = "Info") },
            label = { Text(stringResource(R.string.Info)) }
        )
    }
}


@Preview(showBackground = true)
@Composable
fun LookLookMainLayout() {
    KotlinProjectTheme {
        MainLayout()
    }
}
