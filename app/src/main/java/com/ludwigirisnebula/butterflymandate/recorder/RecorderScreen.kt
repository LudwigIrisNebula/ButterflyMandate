package com.ludwigirisnebula.butterflymandate.recorder

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RecorderScreen() {
    Text("这里是记录页面")
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "新建蝴蝶记录",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("记录描述（观察、情绪、特征……）") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4
        )

        Button(
            onClick = { /* 之后加拍照，这里先留空 */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("添加照片（暂未实现）")
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { /* 之后加保存 */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("保存记录（暂未实现）")
        }
    }
}
