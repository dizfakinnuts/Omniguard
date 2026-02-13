package com.omniguard.feature.voice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.omniguard.data.Task
import com.omniguard.data.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VoiceViewModel @Inject constructor(
    private val voiceProcessor: VoiceProcessor,
    private val taskRepository: TaskRepository
) : ViewModel() {

    val isListening: StateFlow<Boolean> = voiceProcessor.isListening
    val spokenText: StateFlow<String> = voiceProcessor.spokenText

    fun startListening() {
        voiceProcessor.startListening()
    }

    fun stopListening() {
        voiceProcessor.stopListening()
    }

    // This would be called when a "command" is detected or confirmed
    fun processCommand(text: String) {
        // Simple heuristic for demo: "Add task [title]"
        if (text.startsWith("add task", ignoreCase = true)) {
            val title = text.removePrefix("add task").trim()
            if (title.isNotEmpty()) {
                viewModelScope.launch {
                    taskRepository.addTask(Task(title = title))
                    voiceProcessor.speak("Added task: $title")
                }
            }
        }
    }
}
