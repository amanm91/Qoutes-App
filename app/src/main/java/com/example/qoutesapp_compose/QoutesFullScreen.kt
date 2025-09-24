package com.example.qoutesapp_compose

import android.app.Activity.RESULT_OK
import android.content.ClipData
import android.content.ClipboardManager
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.doOnLayout
import androidx.core.view.drawToBitmap
import java.io.OutputStream

class QoutesFullScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            show(intent)
        }
    }
}

@Composable
fun show(intent: Intent) {
    val context = LocalContext.current
    val qouteID = intent.getIntExtra("qouteID", -1)
    val qoute = intent.getStringExtra("qoute")
    val author = intent.getStringExtra("author")

    val isFav = remember { mutableStateOf(FavoriteManager.isFavrite(qouteID)) }
    val qouteBoxRef = remember { androidx.compose.ui.node.Ref<ComposeView>() }

    Card(
        modifier = Modifier
            .padding(15.dp, 23.dp, 15.dp, 23.dp)
            .fillMaxSize(),
        shape = RoundedCornerShape(20.dp)
    ) {

        Box(
            modifier = Modifier.fillMaxSize()

        ) {
            AndroidView(
                factory = {
                    ComposeView(it).apply {
                        qouteBoxRef.value = this
                        setContent {
                            Image(
                                painter = painterResource(id = BgImage()),
                                contentDescription = "",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(0.5f)),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {

                                Text(
                                    text = "\" ${qoute!!} \" ",
                                    fontSize = 26.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    style = TextStyle(
                                        lineHeight = 35.sp
                                    ),
                                    modifier = Modifier.padding(17.dp, 2.dp, 15.dp, 2.dp)

                                )
                                Spacer(modifier = Modifier.height(22.dp))
                                Text(
                                    text = "~ ${author!!}",
                                    fontSize = 22.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .padding(end = 20.dp)
                                        .align(Alignment.End)
                                )
                            }
                        }
                    }
                }
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp, 0.dp, 10.dp, 50.dp)
                    .align(Alignment.BottomStart),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    if (isFav.value) {
                        FavoriteManager.removeFavorite(qouteID)
                    } else {
                        FavoriteManager.addFavourite(qouteID, qoute.toString(), author.toString())
                    }

                    isFav.value = !isFav.value
                    val activity = context as? ComponentActivity
                    val resultIntent = Intent().apply {
                        putExtra("isFavChanged", isFav.value)
                        putExtra("qoteID", qouteID)
                    }
                    activity?.setResult(RESULT_OK, resultIntent)
                }) {
                    Icon(
                        painter = painterResource(id = if (isFav.value) R.drawable.heart_like else R.drawable.heart),
                        contentDescription = "",
                        tint = Color.Red
                    )
                }
                IconButton(onClick = {
                    val clipboard =
                        context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    val clip = ClipData.newPlainText("qoute", qoute)
                    clipboard.setPrimaryClip(clip)
                    Toast.makeText(context, "Qoute Copied", Toast.LENGTH_SHORT).show()
                }) {
                    Icon(
                        painter = painterResource(id = R.drawable.copy),
                        contentDescription = "",
                        tint = Color.White
                    )
                }
                IconButton(onClick = {
                    qouteBoxRef.value?.let { view ->
                        view.doOnLayout {
                            val bitmap = view.drawToBitmap()
                            SaveInGallery(context, bitmap)
                        }
                    }
                }) {

                    Icon(
                        painter = painterResource(id = R.drawable.saved),
                        contentDescription = null,
                        tint = Color.White
                    )
                }
                IconButton(onClick = {
                    val shareQoute = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "Qoute")
                        putExtra(Intent.EXTRA_TEXT, "\"$qoute\" ~ $author ")
                    }
                    context.startActivity(Intent.createChooser(shareQoute, "share qoute"))
                }) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_share_24),
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }
    }
}
fun BgImage() : Int{
    var Image=listOf(
        R.drawable.qbg1,
        R.drawable.qbg2,
        R.drawable.qbg3,
        R.drawable.qbg4,
        R.drawable.qbg5,
        R.drawable.qbg6,
        R.drawable.qbg7,
        R.drawable.qbg8,
        R.drawable.qbg9,
        R.drawable.qbg10,
        R.drawable.qbg11,
        R.drawable.qbg12,
        R.drawable.qbg13,
        R.drawable.qbg14,
        R.drawable.qbg15,
        R.drawable.qbg16,
        R.drawable.qbg17,
        R.drawable.qbg18,
        R.drawable.qbg19,
        R.drawable.qbg20,
    )
return Image.random()

}
fun SaveInGallery(context: Context, bitmap: Bitmap) {
    val filename = "qoute_${System.currentTimeMillis()}.png"
    val fos: OutputStream?
    val contentValues = ContentValues().apply {
        put(MediaStore.Images.Media.DISPLAY_NAME, filename)
        put(MediaStore.Images.Media.MIME_TYPE, "image/png")
        put(MediaStore.Images.Media.RELATIVE_PATH, "DCIM/QoutesApp")
        put(MediaStore.Images.Media.IS_PENDING, 1)
    }

    val contentResolver = context.contentResolver
    val uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)

    uri?.let {
        fos = contentResolver.openOutputStream(it)
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos!!)
        fos?.close()

        contentValues.clear()
        contentValues.put(MediaStore.Images.Media.IS_PENDING, 0)
        contentResolver.update(it, contentValues, null, null)

        Toast.makeText(context, "Quote Saved In Gallery", Toast.LENGTH_SHORT).show()
    }
}