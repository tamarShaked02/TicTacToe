package com.tictactoe

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var currentPlayer = "X"
    private var board = Array(9) { "" }
    private var isGameActive = true

    private lateinit var statusTextView: TextView
    private lateinit var resetButton: Button
    private val buttons = arrayOfNulls<Button>(9)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusTextView = findViewById(R.id.statusTextView)
        resetButton = findViewById(R.id.resetButton)

        for (i in 0..8) {
            val buttonId = resources.getIdentifier("button$i", "id", packageName)
            buttons[i] = findViewById(buttonId)
            buttons[i]?.setOnClickListener { onButtonClick(it as Button, i) }
        }

        resetButton.setOnClickListener { resetGame() }
    }

    private fun onButtonClick(button: Button, index: Int) {
        if (board[index] != "" || !isGameActive) return

        board[index] = currentPlayer
        button.text = currentPlayer

        if (checkWin()) {
            statusTextView.text = "Player $currentPlayer Wins!"
            isGameActive = false
            resetButton.visibility = View.VISIBLE
        } else if (board.all { it != "" }) {
            statusTextView.text = "It's a Draw!"
            isGameActive = false
            resetButton.visibility = View.VISIBLE
        } else {
            currentPlayer = if (currentPlayer == "X") "O" else "X"
            statusTextView.text = "Player $currentPlayer's Turn"
        }
    }

    private fun checkWin(): Boolean {
        val winPositions = arrayOf(
            intArrayOf(0, 1, 2), intArrayOf(3, 4, 5), intArrayOf(6, 7, 8), // Rows
            intArrayOf(0, 3, 6), intArrayOf(1, 4, 7), intArrayOf(2, 5, 8), // Columns
            intArrayOf(0, 4, 8), intArrayOf(2, 4, 6)              // Diagonals
        )

        for (pos in winPositions) {
            if (board[pos[0]] != "" && board[pos[0]] == board[pos[1]] && board[pos[0]] == board[pos[2]]) {
                return true
            }
        }
        return false
    }

    private fun resetGame() {
        currentPlayer = "X"
        board = Array(9) { "" }
        isGameActive = true
        statusTextView.text = "Player X's Turn"
        resetButton.visibility = View.GONE
        for (button in buttons) {
            button?.text = ""
        }
    }
}
