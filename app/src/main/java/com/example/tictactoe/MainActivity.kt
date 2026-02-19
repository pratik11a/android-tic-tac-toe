package com.example.tictactoe

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val board = MutableList(9) { "" }
    private var currentPlayer = "X"
    private var gameOver = false

    private lateinit var statusText: TextView
    private lateinit var cells: List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        cells = listOf(
            findViewById(R.id.cell0), findViewById(R.id.cell1), findViewById(R.id.cell2),
            findViewById(R.id.cell3), findViewById(R.id.cell4), findViewById(R.id.cell5),
            findViewById(R.id.cell6), findViewById(R.id.cell7), findViewById(R.id.cell8)
        )

        cells.forEachIndexed { index, button ->
            button.setOnClickListener { onCellClicked(index, button) }
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener { resetGame() }
        updateStatus("Player $currentPlayer's turn")
    }

    private fun onCellClicked(index: Int, button: Button) {
        if (gameOver || board[index].isNotEmpty()) return

        board[index] = currentPlayer
        button.text = currentPlayer

        if (hasWinner(currentPlayer)) {
            gameOver = true
            updateStatus("Player $currentPlayer wins!")
            return
        }

        if (board.all { it.isNotEmpty() }) {
            gameOver = true
            updateStatus("It's a draw!")
            return
        }

        currentPlayer = if (currentPlayer == "X") "O" else "X"
        updateStatus("Player $currentPlayer's turn")
    }

    private fun hasWinner(player: String): Boolean {
        val winningPositions = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // columns
            listOf(0, 4, 8), listOf(2, 4, 6) // diagonals
        )

        return winningPositions.any { line ->
            line.all { board[it] == player }
        }
    }

    private fun resetGame() {
        board.indices.forEach { board[it] = "" }
        cells.forEach { it.text = "" }
        currentPlayer = "X"
        gameOver = false
        updateStatus("Player $currentPlayer's turn")
    }

    private fun updateStatus(message: String) {
        statusText.text = message
    }
}
