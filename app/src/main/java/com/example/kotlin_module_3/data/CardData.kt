
package com.example.kotlin_module_3.data

import com.example.kotlin_module_3.R
import com.example.kotlin_module_3.data.model.CardItem

object CardData {

    val cards = listOf(
        CardItem(
            title = "Тачка 1",
            description = "Это моя машина",
            imageResource = R.drawable.photo1
        ),
        CardItem(
            title = "Тачка 2",
            description = "Классическая машина джава разработчика",
            imageResource = R.drawable.photo2
        ),
        CardItem(
            title = "Тачка 3",
            description = "Современная",
            imageResource = R.drawable.photo3
        ),
        CardItem(
            title = "Тачка 4",
            description = "На такой только по понедельникам",
            imageResource = R.drawable.photo4
        ),
        CardItem(
            title = "Тачка 5",
            description = "Эта мне не нравится",
            imageResource = R.drawable.photo5
        ),
        CardItem(
            title = "Тачка 6",
            description = "Огонь!",
            imageResource = R.drawable.photo6
        ),
        CardItem(
            title = "Тачка 7",
            description = "Я бы на такой катался",
            imageResource = R.drawable.photo7
        ),
        CardItem(
            title = "Тачка 8",
            description = "Крутая",
            imageResource = R.drawable.photo8
        )
    )
}
