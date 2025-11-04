package com.fundschecker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.fundschecker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        
        setupUI()
        observeViewModel()
    }
    
    private fun setupUI() {
        binding.checkFundsButton.setOnClickListener {
            val fundSymbol = binding.fundSymbolEditText.text.toString().trim()
            if (fundSymbol.isNotEmpty()) {
                viewModel.checkFund(fundSymbol)
            } else {
                binding.fundSymbolEditText.error = "Please enter a fund symbol"
            }
        }
    }
    
    private fun observeViewModel() {
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) 
                android.view.View.VISIBLE else android.view.View.GONE
            binding.checkFundsButton.isEnabled = !isLoading
        }
        
        viewModel.fundData.observe(this) { fundData ->
            fundData?.let {
                binding.resultTextView.text = "Fund: ${it.symbol}\nPrice: $${it.price}\nChange: ${it.change}"
            }
        }
        
        viewModel.errorMessage.observe(this) { error ->
            error?.let {
                binding.resultTextView.text = "Error: $it"
            }
        }
    }
}