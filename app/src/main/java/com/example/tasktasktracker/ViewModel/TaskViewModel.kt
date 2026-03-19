package com.example.tasktasktracker.ViewModel

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.tasktasktracker.Model.Task
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TaskViewModel: ViewModel(){
    val taskList = mutableStateListOf<Task>()
//        private set

    private val gson = Gson()

    fun loadTask(context: Context){
        val sharedpref = context.getSharedPreferences("task", Context.MODE_PRIVATE)

        val json = sharedpref.getString("task_list",null)

        if(json != null){
            val type = object : TypeToken<List<Task>>(){}.type

            val savedTask : List<Task> = gson.fromJson(json,type)

            taskList.clear()
            taskList.addAll(savedTask)
//            taskList.clear()
        }
    }

    private fun saveTasks(context: Context){
        val sharedPref = context.getSharedPreferences("task", Context.MODE_PRIVATE)

        val json = gson.toJson(taskList)

        sharedPref.edit().putString("task_list",json).apply()
    }

    fun addTask(title: String, context: Context){
        var valTitle = title
        if(title.length>10){
            valTitle = title.substring(0,10)
        }
        taskList.add(Task(valTitle))
        saveTasks(context)
    }

    fun deleteTask(index: Int, context: Context){
        taskList.removeAt(index)
        saveTasks(context)
    }

    fun checkTask(index: Int, complete: Boolean,context: Context){
        val task = taskList[index]
        taskList[index] = task.copy(isCompleted = complete)
        saveTasks(context)
    }

    fun editTask(index: Int,title: String,context: Context){
        if(!title.isEmpty()){
            var valTitle = title
            if(title.length>20){
                valTitle = title.substring(0,20)
            }
            val task = taskList[index]
            taskList[index] = task.copy(title = valTitle)
            saveTasks(context)
        }
    }
}