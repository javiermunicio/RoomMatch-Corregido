package com.example.roommatch_pmdm.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roommatch_pmdm.domain.model.Rooms
import com.example.roommatch_pmdm.domain.usecase.DeleteRoomUseCase
import com.example.roommatch_pmdm.domain.usecase.ListRoomUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainScreenViewModel(
    private val listRoomUseCase: ListRoomUseCase,
    private val deleteRoomUseCase: DeleteRoomUseCase
) : ViewModel() {
    private val _rooms = MutableStateFlow<List<Rooms>>(emptyList())
    val rooms: StateFlow<List<Rooms>> = _rooms.asStateFlow()

    init {
        viewModelScope.launch {
            listRoomUseCase().collect { listaDeFirebase ->
                _rooms.value = listaDeFirebase
            }
        }
    }

    fun deleteMovie(id: String) {
        viewModelScope.launch {
            deleteRoomUseCase(id)
        }
    }

    fun toggleCheck(id: String) {
        _rooms.value = _rooms.value.map { room ->
            if (room.id == id) {
                room.copy(check = !room.check)
            } else {
                room
            }
        }
    }
}