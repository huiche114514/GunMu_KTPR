package com.nanaki.kotlinproject.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nanaki.kotlinproject.R

@Composable
fun SettingsScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        Text(stringResource(R.string.Settings))
    }
}

@Preview(showBackground = true)
@Composable
fun LookLookSettingsScreen() {
    SettingsScreen()
}