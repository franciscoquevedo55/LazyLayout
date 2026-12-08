package udg.cuvalles.mx.lazylayout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import udg.cuvalles.mx.lazylayout.ui.theme.LazyLayoutTheme

data class Track(
    val index: Int,
    val name: String,
    val artist: String,
    val length: String
)

val tracksData = listOf(
    Track(1, "Hey Jude", "The Beatles", "7:11"),
    Track(2, "Bohemian Rhapsody", "Queen", "5:55"),
    Track(3, "Hotel California", "Eagles", "6:30"),
    Track(4, "Smells Like Teen Spirit", "Nirvana", "5:01"),
    Track(5, "Imagine", "John Lennon", "3:03"),
    Track(6, "Billie Jean", "Michael Jackson", "4:54"),
    Track(7, "Sweet Child O' Mine", "Guns N' Roses", "5:56"),
    Track(8, "Wonderwall", "Oasis", "4:18"),
    Track(9, "Bad Habits", "Ed Sheeran", "3:51"),
    Track(10, "Heat Waves", "Glass Animals", "3:58"),
    Track(11, "Circles", "Post Malone", "3:35"),
    Track(12, "Sunflower", "Post Malone, Swae Lee", "2:38"),
    Track(13, "Believer", "Imagine Dragons", "3:24"),
    Track(14, "Counting Stars", "OneRepublic", "4:17"),
    Track(15, "Yellow", "Coldplay", "4:29"),
    Track(16, "Viva La Vida", "Coldplay", "4:02"),
    Track(17, "Take On Me", "a-ha", "3:45"),
    Track(18, "Midnight City", "M83", "4:03"),
    Track(19, "Nightcall", "Kavinsky", "4:19"),
    Track(20, "Starlight", "Muse", "4:00")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazyLayoutTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlaylistScreen(
                        tracks = tracksData,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PlaylistScreen(tracks: List<Track>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 20.dp)
    ) {
        item {
            Text(
                text = "Mas escuchadas",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 10.dp)
            )
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(tracks, key = { it.index }) { item ->
                    FeaturedTrackCard(track = item)
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Mi biblioteca",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp, top = 18.dp, bottom = 8.dp)
            )
        }

        items(tracks, key = { it.index }) { item ->
            TrackItemRow(track = item)
        }
    }
}

@Composable
fun FeaturedTrackCard(track: Track) {
    Card(
        modifier = Modifier
            .width(165.dp)
            .height(110.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "#${track.index}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.65f)
            )
            Column {
                Text(
                    text = track.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    maxLines = 1,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = track.artist,
                    fontSize = 13.sp,
                    maxLines = 1,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun TrackItemRow(track: Track) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${track.index}",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.width(30.dp)
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = track.name,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = track.artist,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
            }
            Text(
                text = track.length,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlaylistPreview() {
    LazyLayoutTheme {
        PlaylistScreen(tracks = tracksData)
    }
}