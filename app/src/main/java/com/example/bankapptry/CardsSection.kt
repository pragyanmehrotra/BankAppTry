package com.example.bankapptry

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bankapptry.data.Card
import com.example.bankapptry.ui.theme.Purple40
import com.example.bankapptry.ui.theme.PurpleGrey80


val cards = listOf(
    Card(
        cardType = "VISA",
        cardNumber = "1354 3454 6576 3434",
        cardName = "Business",
        balance = 43.54,
        color = getGradient(PurpleGrey80  , Purple40)
    ),
    Card(
        cardType = "MASTERCARD",
        cardNumber = "5465 6423 2454 6577",
        cardName = "Savings",
        balance = 6543.42,
        color = getGradient(PurpleGrey80, Purple40)
    )
)


fun getGradient(
    startColor: Color,
    endColor: Color
): Brush {
    return Brush.horizontalGradient(
        colors = listOf(startColor, endColor)
    )
}



@Composable
fun CardItem(index: Int) {
    var card = cards[index]
    var lastItemPaddingEnd = 0.dp
    if (index == cards.size - 1) {
        lastItemPaddingEnd = 16.dp
    }
    var image = painterResource(id = R.drawable.ic_visa)
    if (card.cardType == "MASTERCARD") {
        image = painterResource(id = R.drawable.ic_mastercard)
    }
    Box(modifier = Modifier
        .padding(start = 16.dp, end = lastItemPaddingEnd)
    ) {
        Column  (
            modifier = Modifier
                .clip(RoundedCornerShape(25.dp))
                .background(card.color)
                .width(250.dp)
                .height(160.dp)
                .clickable {}
                .padding(vertical = 12.dp, horizontal = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ){
            Image(painter = image,
                contentDescription = card.cardName,
                modifier = Modifier.width(60.dp)
            )

            Text(text = card.cardName,
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold)

            Text(text = "$ ${card.balance}",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold)

            Text(text = card.cardNumber,
                color = Color.White,
                fontSize = 18 .sp,
                fontWeight = FontWeight.Bold)
        }
    }
}

@Preview
@Composable
fun CardsSection() {
    LazyRow () {
        items(cards.size){ index ->
            CardItem(index)
        }
    }
}