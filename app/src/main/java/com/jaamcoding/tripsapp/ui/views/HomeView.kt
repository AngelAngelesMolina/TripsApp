package com.jaamcoding.tripsapp.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jaamcoding.tripsapp.ui.core.HomeTripCard

@Composable
fun HomeView() {
    HomeViewContent()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeViewContent() {
    Scaffold(floatingActionButton = {
        ExtendedFloatingActionButton(onClick = {}, icon = {
            Icon(Icons.Filled.AddCircle, contentDescription = "Menu")
        }, text = {
            Text("Add trip")
        })
    }, topBar = {
        TopAppBar(title = {
            Text(text = "Home")
        }, navigationIcon = {
            IconButton(
                onClick = { }
            ) {
                Icon(Icons.Filled.Menu, contentDescription = "Menu")
            }
        }

        )
    }) { innerPadding ->
        Column(modifier =Modifier.padding(innerPadding).padding(horizontal = 16.dp)) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(10) {
                    HomeTripCard(modifier = Modifier.padding(bottom = 8.dp))
                }
            }
            //HomeTripCard()
        }

    }
}

@Preview
@Composable
fun HomeViewPreview() {
    HomeViewContent()
}