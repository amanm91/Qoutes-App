package com.example.qoutesapp_compose

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qoutesapp_compose.roomDataBase.FavoriteDataBase
import com.example.qoutesapp_compose.roomDataBase.FavoriteQoutess


@Composable
fun showQoutes(category: String) {
    val context = LocalContext.current
    val qoutess = remember { loadQoutes(context).filter { it.category.equals(category) } }

    LazyColumn( modifier = Modifier.padding(top = 50.dp)) {
        items(qoutess.size)
        { index ->
            val qoute = qoutess[index]
            AllQoutesUI(
                qoute = qoute.qoute,
                writer_name = qoute.author,
                id = qoute.id
            )

        }
    }
}

@Composable
fun FavoritesScreen() {

    val favorites = remember { FavoriteManager.getAllFavorite() }

    LazyColumn( modifier = Modifier.padding(top = 50.dp)) {
        items(favorites.size) { index ->
            val fav = favorites[index]
            AllQoutesUI(
                qoute = fav.qoutess,
                writer_name = fav.author_name,
                id = fav.id
            )
        }
    }
}


@Composable
fun AllQoutesUI(
    qoute: String,
    writer_name: String,
    id: Int
) {
    val isFav = remember { mutableStateOf(FavoriteManager.isFavrite(id)) }
    val context = LocalContext.current

        val launcher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val updateID=result.data?.getIntExtra("qoteID",-1)?: -1
                    val changed = result.data?.getBooleanExtra("isFavChanged", false)?: false
                if (changed) {
                    isFav.value = !isFav.value
                }
                else{
                    isFav.value = !isFav.value
                }
            }
    }
    Card(
        modifier = Modifier
            .padding(12.dp, 13.dp, 12.dp, 10.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier
                .background(QbgColor())
                .clickable {
                    val intent = Intent(context, QoutesFullScreen::class.java).apply {
                        putExtra("qouteID", id)
                        putExtra("qoute", qoute)
                        putExtra("author", writer_name)
                    }
                    launcher.launch(intent)
                }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp, 2.dp, 8.dp, 7.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier.padding(2.dp),
                    painter = painterResource(id = R.drawable.quotation_right),
                    contentDescription = null
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(0.5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = {
                        val clipboard =
                            context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("qoutes", qoute)
                        clipboard.setPrimaryClip(clip)
                        Toast.makeText(context, "Qoutes Copied!", Toast.LENGTH_SHORT).show()

                    }) {
                        Icon(
                            painter = painterResource(id = R.drawable.copy_svgrepo_com),
                            contentDescription = ""
                        )
                    }
                    IconButton(onClick = {
                        if (isFav.value) {
                            FavoriteManager.removeFavorite(id)
                        } else {
                            FavoriteManager.addFavourite(id, qoute, writer_name)
                        }
                        isFav.value = !isFav.value
                    }) {
                        Icon(
                            painter = painterResource(id = if (isFav.value) R.drawable.heart_like_svgrepo_com else R.drawable.heart_svgrepo_com),
                            contentDescription = "",
                            tint = Color.Red
                        )
                    }
                }
            }
            Text(
                text = qoute,
                fontSize = 24.sp,
                style = TextStyle(
                    lineHeight = 28.sp
                ),
                modifier = Modifier.padding(9.dp, 4.dp, 1.dp, 5.dp)
            )
            Text(
                text = "- $writer_name",
                style = MaterialTheme.typography.titleMedium,
                fontStyle = FontStyle.Italic,
                fontSize = 20.sp,
                modifier = Modifier.padding(32.dp, 4.dp, 0.dp, 10.dp)
            )
        }
    }
}

object FavoriteManager {
    private lateinit var db: FavoriteDataBase

    fun init(context: Context) {
        db = FavoriteDataBase.getDatabase(context)
    }

    fun addFavourite(id: Int, qoute: String, writer: String) {
        db.FavoriteQouteDao().insert(FavoriteQoutess(id, qoute, writer))
    }

    fun removeFavorite(id: Int) {
        db.FavoriteQouteDao().delete(FavoriteQoutess(id, "", ""))
    }

    fun isFavrite(id: Int): Boolean {
        return db.FavoriteQouteDao().isFavouriteQ(id)
    }

    fun getAllFavorite(): List<FavoriteQoutess> {
        return db.FavoriteQouteDao().getAll()
    }
}

@Composable
fun QbgColor(): Color {
    return remember {
        val colors = listOf(
            Color(0xFFFFF3E0), Color(0xFFD8E4ED), Color(0xFFC5E3DC),
            Color(0xFFF3D8F7), Color(0xFFDFDEC4), Color(0xFFFFFDE7),
            Color(0xFABCBCE3), Color(0xFAFFEBEE), Color(0xFFD3FDE7),
            Color(0xFFD0F5DC), Color(0xFFD2E7F7), Color(0xAFE6DCEE),
            Color(0xFFF1CECE), Color(0xFFEBEEF2), Color(0xFFF1CCD7),
            Color(0xFAEEE2DC), Color(0xFDE1BAF0), Color(0xFF92C1D0),
            Color(0xFFD8C7D3), Color(0xAAC9D4E5), Color(0xDFCAF4EA),
            Color(0xFFE6C3C3), Color(0xC2D0E5CC), Color(0xFFF8DDDD),
            Color(0xFFE0CDE3), Color(0xFADCC8A6), Color(0xFFE8D9EB),
            Color(0xFFA6C6C0), Color(0xFFC5D0D7), Color(0xFFE4F4DA),
            Color(0xFFEBC7C5), Color(0xFFE5BEC3), Color(0xFFE5C1CB),
            Color(0xFFD7C7AC), Color(0xFDC0E6D9), Color(0xFFA5CCD8)
            )
        colors.random()
    }
}