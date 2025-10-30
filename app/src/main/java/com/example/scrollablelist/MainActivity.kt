package com.example.scrollablelist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scrollablelist.data.datasource

import com.example.scrollablelist.ui.theme.ScrollableListTheme




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScrollableListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlacesApp()
                }
            }
        }
    }
}

@Composable
fun PlacesApp(){
    val layoutDirection= LocalLayoutDirection.current
    Surface(
        modifier=Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(
                start= WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end= WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection)
            )
    ){ PlacesList(
        placeList = datasource().loadPlaces(),
        modifier = Modifier

    )
    }
}


@Composable
fun PlaceCard(places: places, modifier: Modifier=Modifier){
    Card(modifier=modifier){
        Column{
            Image(
                painter= painterResource(places.imageResourceId),
                contentDescription= stringResource(places.stringResourceId),
                modifier= Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = LocalContext.current.getString(places.stringResourceId),
                modifier= Modifier.padding(16.dp)
                    .height(90.dp),
                style= MaterialTheme.typography.headlineSmall
            )
        }
    }

}
@Composable
fun PlacesList(placeList: List<places>,modifier:Modifier=Modifier){
    LazyVerticalGrid(
        columns= GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier=modifier)
    {
         items(placeList){place->
             PlaceCard(
                 places = place,
                 modifier= Modifier.padding(8.dp)
             )

         }
    }
    
}

@Preview(showBackground = true)
@Composable
fun PlacesPreview() {
    ScrollableListTheme {
        PlacesApp()
    }
}