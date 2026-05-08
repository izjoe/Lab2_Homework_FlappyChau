package com.example.flappychau

import android.app.Activity
import android.os.Bundle
import com.example.flappychau.ui.GameView

class GameActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val isAi = intent.getBooleanExtra("isAi", false)
        val gameView = GameView(this, isAi)
        setContentView(gameView)
    }
}
