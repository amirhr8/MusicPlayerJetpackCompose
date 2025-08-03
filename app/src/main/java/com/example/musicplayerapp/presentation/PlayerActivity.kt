package com.example.musicplayerapp.presentation

import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.musicplayerapp.R
import com.example.musicplayerapp.data.Song
import com.example.musicplayerapp.ui.screen.PlayerScreen

class PlayerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val mySongList = intent.getParcelableArrayListExtra<Song>("songList") ?: emptyList()
        val initialIndex = intent.getIntExtra("position", 0)
        Log.d("3636", "Songs received: ${mySongList.size}, Initial Index: $initialIndex")

        setContent {
            PlayerScreen(
                songList = mySongList,
                initialIndex = initialIndex,
                onBack = {
                    finish()
                }
            )
            Log.e("3636", "Songs received: ${mySongList.size}, Initial Index: $initialIndex")


        }
    }
}
