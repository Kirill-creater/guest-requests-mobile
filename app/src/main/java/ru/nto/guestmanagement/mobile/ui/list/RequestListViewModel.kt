package ru.nto.guestmanagement.mobile.ui.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import ru.nto.guestmanagement.mobile.data.RequestStatus
import ru.nto.guestmanagement.mobile.data.RequestSummary

class RequestListViewModel : ViewModel() {
    var requests by mutableStateOf(emptyList<RequestSummary>())
    var selectedFilter by mutableStateOf<RequestStatus?>(null)
    var hasLoaded by mutableStateOf(false)
}