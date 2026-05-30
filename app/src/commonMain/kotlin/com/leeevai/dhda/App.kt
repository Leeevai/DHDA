package com.leeevai.dhda

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    MaterialTheme {
        var input by remember { mutableStateOf("") }
        var store by remember { mutableStateOf(TodoListStore()) }
        val todos = store.items()

        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "DHDA Todo", style = MaterialTheme.typography.headlineSmall)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Add a task") },
                    modifier = Modifier.weight(1f),
                )
                Button(onClick = {
                    val updatedStore = TodoListStore(store.items())
                    if (updatedStore.add(input) != null) {
                        store = updatedStore
                        input = ""
                    }
                }) {
                    Text("Add")
                }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                items(todos, key = { it.id }) { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Checkbox(
                            checked = item.completed,
                            onCheckedChange = {
                                val updatedStore = TodoListStore(store.items())
                                updatedStore.toggle(item.id)
                                store = updatedStore
                            },
                        )
                        Text(
                            text = if (item.completed) "✔ ${item.title}" else item.title,
                            modifier = Modifier.weight(1f),
                        )
                        TextButton(onClick = {
                            val updatedStore = TodoListStore(store.items())
                            updatedStore.remove(item.id)
                            store = updatedStore
                        }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}
