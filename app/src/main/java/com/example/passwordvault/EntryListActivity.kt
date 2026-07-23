package com.example.passwordvault

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.passwordvault.ui.theme.PasswordVaultTheme

class EntryListActivity : ComponentActivity() {
    var listEntry = mutableStateListOf("Github", "Gitlab", "Facebook", "Netflix", "Gmail")
    var dummyData = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PasswordVaultTheme {
                Scaffold(
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = {
                                Toast.makeText(this, "Add new entry $dummyData", Toast.LENGTH_SHORT).show()
                                listEntry.add("New Entry $dummyData")
                                dummyData++
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Add new entry"
                            )
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    ListView(Modifier.padding(innerPadding), listEntry)
                }
            }
        }
    }
}

@Composable
fun ListView(modifier: Modifier = Modifier, listEntry: List<String>) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 10.dp)
    ) {
        items(listEntry.size) { i ->
            ItemView(listEntry[i])
        }
    }
}

@Composable
fun ItemView(text: String = "") {
    Text(
        text = text,
        fontSize = 20.sp
    )
}

fun getData(): List<String> {
    return mutableListOf("Github", "Gitlab", "Facebook", "Netflix", "Gmail")
}

@Preview(showBackground = true)
@Composable
fun EntryListPreview() {
    PasswordVaultTheme {
        ListView(listEntry = getData())
    }
}