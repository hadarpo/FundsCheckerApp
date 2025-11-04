package com.fundschecker

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _fundData = MutableLiveData<FundData?>()
    val fundData: LiveData<FundData?> = _fundData
    
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage
    
    private val repository = FundRepository()
    
    fun checkFund(symbol: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            _fundData.value = null
            
            try {
                val result = repository.getFundData(symbol)
                _fundData.value = result
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Unknown error occurred"
            } finally {
                _isLoading.value = false
            }
        }
    }
}