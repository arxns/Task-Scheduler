package com.example.tasksheulder.Bar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.tasksheulder.R
import com.example.tasksheulder.ui.theme.BackgroundColor
import com.example.tasksheulder.ui.theme.BarColor
import com.example.tasksheulder.ui.theme.TextColor

@Composable
fun AppBottomBar(
) {
    NavigationBar(
        modifier = Modifier.height(100.dp),
        containerColor = BarColor
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().size(25.dp)
        ) {
            NavigationBarItem(
                selected = true,
                onClick = {},
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.main),
                        contentDescription = null
                    )
                },
                label = {
                    Text(
                        text = "Планировщик",
                        color = TextColor,
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(50))
                            .background(color = BackgroundColor.copy(0.2f))
                    )
                }
            )
            NavigationBarItem(
                selected = true,
                onClick = {},
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.water),
                        contentDescription = null
                    )
                },
                label = {
                    Text(
                        text = "Трекер воды",
                        color = TextColor,
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(50))
                            .background(color = BackgroundColor.copy(0.2f))
                    )
                }
            )
            NavigationBarItem(
                selected = true,
                onClick = {},
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.sleep),
                        contentDescription = null
                    )
                },
                label = {
                    Text(
                        text = "Трекер сна",
                        color = TextColor,
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(50))
                            .background(color = BackgroundColor.copy(0.2f))
                    )
                }
            )
        }
    }
}