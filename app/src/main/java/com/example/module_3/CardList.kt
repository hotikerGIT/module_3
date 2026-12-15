package com.example.module_3

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.module_3.ui.theme.AppTheme


val cardList = listOf(
    CardItem(
        R.drawable.image1,
        "Карточка 1",
        "Описание первой карточки"
    ),
    CardItem(
        R.drawable.image2,
        "Карточка 2",
        "Описание второй карточки"
    )
)

@Composable
fun ListSample(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = cardList) { item ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        vertical = 6.dp,
                        horizontal = 12.dp
                    )
            ) {
                Row {
                    Image(
                        painter = painterResource(
                            id = item.imageResource
                        ),
                        contentDescription = item.title,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .height(128.dp)
                            .width(128.dp),
                        contentScale = ContentScale.Crop
                    )

                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = item.description,
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ListSampleCustomPreview() {
    // кастомная тема
    AppTheme {
        ListSample(
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListSampleNormalPreview() {
    // обычная тема
    MaterialTheme {
        ListSample(
            modifier = Modifier.fillMaxSize()
        )
    }
}
