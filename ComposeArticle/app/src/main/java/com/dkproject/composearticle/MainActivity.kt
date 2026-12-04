package com.dkproject.composearticle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dkproject.composearticle.ui.theme.ComposeArticleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeArticleTheme {
                Surface(modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background) {
                    ComposableArticleApp()
                }
            }
        }
    }
}

@Composable
fun ComposableArticleApp(){
    ArticleCard(
        title= stringResource(R.string.compose_article_title),
        shortDesc = stringResource(R.string.compose_article_paragraph1),
        longDesc = stringResource(R.string.compose_article_paragraph2),
        imagePainter = painterResource(R.drawable.bg_compose_background)
    )
}

@Composable
fun ArticleCard(
    title: String,
    shortDesc: String,
    longDesc: String,
    imagePainter: Painter,
    modifier: Modifier = Modifier
){

    Column(modifier = modifier) {
        Image(
            painter = imagePainter,
            contentDescription = null
        )
        Text(
            text = title,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(16.dp)
        )
        Text(
            text = shortDesc,
            modifier = Modifier
                .padding(16.dp),
            textAlign = TextAlign.Justify
        )
        Text(
            text = longDesc,
            modifier=Modifier
                .padding(16.dp),
            textAlign = TextAlign.Justify
        )

    }
}

@Composable
fun Article(title: String, p1: String, p2:String, modifier: Modifier = Modifier) {
    Column {
        ArticleImage()
        ArticleBody(
            title = title,
            p1= p1,
            p2= p2
        )
    }
}

@Composable
fun ArticleImage(modifier: Modifier = Modifier){
    val image = painterResource(R.drawable.bg_compose_background)
    Image(
        painter = image,
        contentDescription = null,
        contentScale = ContentScale.FillWidth
    )
}

@Composable
fun ArticleBody(title: String, p1: String, p2: String,  modifier: Modifier = Modifier){
    Column(modifier){
        Text(text = title, fontSize = 24.sp, modifier = Modifier.padding(16.dp))
        Text(text = p1, modifier = Modifier.padding(16.dp), textAlign = TextAlign.Justify)
        Text(text = p2, modifier=Modifier.padding(16.dp), textAlign = TextAlign.Justify)
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeArticleTheme {
//        ArticleImage(modifier = Modifier)
//        Article(
//            title = stringResource(R.string.compose_article_title),
//            p1= stringResource(R.string.compose_article_paragraph1),
//            p2 = stringResource(R.string.compose_article_paragraph2)
//        )
        ComposableArticleApp()
    }
}