package com.example.flightsearch.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flightsearch.data.repository.FlightRepository
import com.example.flightsearch.datastore.SearchDataStore
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class FlightViewModel(
    private val repository: FlightRepository,
    private val dataStore: SearchDataStore
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    private val _selectedAirport = MutableStateFlow<String?>(null)
    val selectedAirport = _selectedAirport.asStateFlow()

    val airports = _query
        .debounce(300)
        .flatMapLatest {
            if (it.isEmpty()) flowOf(emptyList())
            else repository.searchAirports(it)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    val flights = _selectedAirport
        .flatMapLatest {
            if (it == null) flowOf(emptyList())
            else repository.getFlights(it)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    val favorites = repository.getFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    init {
        viewModelScope.launch {
            dataStore.lastQuery.collect {
                if (it.isNotEmpty()) {
                    _query.value = it
                }
            }
        }
    }

    fun updateQuery(q: String) {
        _query.value = q
        _selectedAirport.value = null

        viewModelScope.launch {
            dataStore.saveQuery(q)
        }
    }

    fun selectAirport(iata: String) {
        _selectedAirport.value = iata
    }

    fun toggleFavorite(dep: String, dest: String) {
        viewModelScope.launch {
            repository.toggleFavorite(dep, dest)
        }
    }
}


