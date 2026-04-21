package com.example.midterm_01

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.midterm_01.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity(){

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Intent에서 대이터 수신
        val name = intent.getStringExtra("EXTRA_NAME") ?: "이름없음"
        val age = intent.getIntExtra("EXTRA_AGE", 0)
        val bio = intent.getStringExtra("EXTRA_BIO") ?: ""

        binding.tvName.text = name
        binding.tvAge.text = "${age}세"
        binding.tvBio.text = bio
        
        
        // 돌아가기 버튼
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}