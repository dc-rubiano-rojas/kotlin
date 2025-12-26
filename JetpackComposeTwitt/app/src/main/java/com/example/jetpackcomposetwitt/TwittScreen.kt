package com.example.jetpackcomposetwitt

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyTwitterScreen() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ProfileImage()
        var chat by remember { mutableStateOf(false) }
        var rt by remember { mutableStateOf(false) }
        var like by remember { mutableStateOf(false) }

        Column(
            Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp)
        ) {
            Header()
            Body()
            Row(
                Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SocialIcon(
                    modifier = Modifier.weight(1f),
                    unselectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_chat),
                            "",
                            tint = Color(0xFF7E8B98)
                        )
                    },
                    selectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_chat_filled),
                            "",
                            tint = Color(0xFF7E8B98)
                        )
                    },
                    isSelected = chat
                ) {
                    chat = !chat
                }

                SocialIcon(
                    modifier = Modifier.weight(1f),
                    unselectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_rt),
                            "",
                            tint = Color(0xFF7E8B98)
                        )
                    },
                    selectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_rt),
                            "",
                            tint = Color(0xFF00FF27)
                        )
                    },
                    isSelected = rt
                ) { rt = !rt }

                SocialIcon(
                    modifier = Modifier.weight(1f),
                    unselectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_like),
                            "",
                            tint = Color(0xFF7E8B98)
                        )
                    },
                    selectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_like_filled),
                            "",
                            tint = Color(0xFFFF0000)
                        )
                    },
                    isSelected = like
                ) { like = !like }
            }
        }
    }
}

@Composable
fun SocialIcon(
    modifier: Modifier,
    unselectedIcon: @Composable () -> Unit,
    selectedIcon: @Composable () -> Unit,
    isSelected: Boolean,
    onItemSelected: () -> Unit
) {
    val defaultValue = 1

    Row(
        modifier = modifier.clickable { onItemSelected() },
        verticalAlignment = Alignment.CenterVertically
    ) {

        if (isSelected) {
            selectedIcon()
        } else {
            unselectedIcon()
        }

        Text(
            text = if (isSelected) (defaultValue + 1).toString() else defaultValue.toString(),
            color = Color(0xFF7E8B98),
            fontSize = 12.sp,
            modifier = Modifier.padding(start = 4.dp)
        )
    }

}


@Composable
fun Body() {
    Text(
        text = "Descripcion id alfgo asobre d texto descripcion larga sobre texto descripcion " +
                "larga sobre texto descripcion larga sobre texto descripcion larga dw dasdasd texto",
        Modifier.padding(bottom = 8.dp), color = Color.White
    )
    Image(
        painter = painterResource(id = R.drawable.profile),
        contentDescription = "My description",
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(80f))
            .width(290.dp)
            .height(200.dp),
        contentScale = ContentScale.Crop,
    )
}

@Composable
fun Header() {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(horizontalArrangement = Arrangement.Start, verticalAlignment =Alignment.CenterVertically) {
            Text(
                text = "Aris",
                Modifier.padding(end = 9.dp),
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
            Text(text = "@AristiDevs ", color = Color(0xFF4D5258))
            Text(text = "4h", color = Color(0xFF4D5258))
        }

        Icon(
            painter = painterResource(id = R.drawable.ic_dots),
            contentDescription = "Share",
            tint = Color.White
        )

    }
}

@Composable
fun ProfileImage() {
    Image(
        painter = painterResource(id = R.drawable.profile),
        contentDescription = "Profile image",
        modifier = Modifier
            .clip(CircleShape)
            .size(65.dp)
    )
}
