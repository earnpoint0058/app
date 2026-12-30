package com.example.proxystore

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proxystore.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var balance = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        refreshBalance()

        binding.btnDeposit.setOnClickListener {
            balance += 100.0
            refreshBalance()
            Toast.makeText(this, "Demo deposit +100 BDT", Toast.LENGTH_SHORT).show()
        }

        binding.btnBuy.setOnClickListener {
            if (balance < 50.0) {
                Toast.makeText(this, "Insufficient balance", Toast.LENGTH_SHORT).show()
                return@setContentView
            }
            balance -= 50.0
            refreshBalance()
            Toast.makeText(this, "Proxy order placed (demo)", Toast.LENGTH_SHORT).show()
        }
    }

    private fun refreshBalance() {
        binding.tvBalance.text = "Wallet Balance: %.2f BDT".format(balance)
    }
}
