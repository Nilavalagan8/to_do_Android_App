package com.example.tasktasktracker.UII

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tasktasktracker.ViewModel.TaskViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyScreen(){
    val viewModel: TaskViewModel = viewModel()
    val context = LocalContext.current
    var text by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    var editt by remember { mutableStateOf(false) }
    var editInd by remember { mutableStateOf(-1) }


    LaunchedEffect(Unit) {
        viewModel.loadTask(context)
    }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showDialog = true
                }
            ) {
                Icon(Icons.Filled.Add, "Add Task")
            }
        },
    )
    { paddingValues ->

            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                Text("header")
                LazyColumn(
                    modifier = Modifier
                        .weight(1f).fillMaxWidth().padding(20.dp)
                ) {
                    itemsIndexed(viewModel.taskList) { index,task ->

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                task.title,
                                fontSize = 20.sp,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(0.4f)
                                )
                            Spacer(modifier = Modifier.width(10.dp))

                            Row(
                                modifier = Modifier.weight(0.6f)
                            ) {
                                Checkbox(
                                    checked = task.isCompleted,
                                    onCheckedChange = { check ->
                                        viewModel.checkTask(index, check, context)
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color.Green
                                    ),
                                    modifier = Modifier.weight(0.1f)
                                )
                                Spacer(modifier = Modifier.width(15.dp))

                                Button(
                                    onClick = {
                                        editt = true
                                        editInd = index
                                        text = task.title
                                        showDialog = true
                                    },
                                    modifier = Modifier.padding(2.dp)
                                        .weight(0.6f)

                                ){
                                    Text("Edit")
                                }
                                Spacer(modifier = Modifier.width(15.dp))
                                Button(
                                    onClick = {
                                        viewModel.deleteTask(index, context)
                                    },
                                    modifier = Modifier.padding(1.dp)
                                        .weight(0.7f)
                                ) {
                                    Text("Delete")
                                }


                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                }
                if(showDialog) {
                    BasicAlertDialog(
                        onDismissRequest = { showDialog = false },
                        modifier = Modifier,

                        ) {
                        Column {
                            if(editt) {
                                TextField(
                                    value = text,
                                    onValueChange = { text = it },
                                    singleLine = true
                                )
                            }
                            else {
                                TextField(
                                    value = text,
                                    onValueChange = { text = it },
                                    singleLine = true
                                )
                            }
                            Button(
                                onClick = {
                                    if(editt && editInd>-1){
                                        viewModel.editTask(editInd,text,context)
                                        editt = false
                                    }
                                    else {
                                        viewModel.addTask(text, context)
                                    }
                                    text =""
                                    showDialog = false
                                }
                            ) {
                                Text("Add")
                            }
                        }
                    }
                }
            }
    }
}


