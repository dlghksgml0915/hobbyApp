package com.example.hobbyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hobbyapp.ui.theme.HobbyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HobbyAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HobbyScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun HobbyScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 앱의 대표 이미지 (drawable 폴더에 photo_sample.png 같은 이미지를 추가해보세요)
        Image(
            painter = painterResource(id = R.drawable.photo_sample),
            contentDescription = "사진 취미 이미지",
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .padding(bottom = 24.dp),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "📸 나의 새로운 취미: 사진 찍기",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "사진 찍기는 세상을 새로운 시선으로 바라보게 해주는 멋진 취미입니다.\n" +
                    "스마트폰으로도 충분히 시작할 수 있고, 일상의 순간을 기록하면서 감성을 표현할 수 있어요.",
            fontSize = 16.sp,
            lineHeight = 24.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* TODO: 향후 갤러리나 카메라 기능 추가 */ },
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("시작해보기")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HobbyScreenPreview() {
    HobbyAppTheme {
        HobbyScreen()
    }
}
