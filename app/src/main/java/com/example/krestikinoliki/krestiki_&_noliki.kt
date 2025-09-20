// made by @Andreyka4_45 | VeroX prjct
package com.example.krestikinoliki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.krestikinoliki.ui.theme.KrestikinolikiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KrestikinolikiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TicTacToeGame()
                }
            }
        }
    }
}

@Composable
fun TicTacToeGame() {
    var board by remember { mutableStateOf(Array(3) { Array(3) { "" } }) }
    var currentPlayer by remember { mutableStateOf("X") }
    var gameOver by remember { mutableStateOf(false) }
    var winner by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Крестики-Нолики",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (gameOver) {
            Text(
                text = if (winner.isNotEmpty()) "Победитель: $winner!" else "Ничья!",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        } else {
            Text(
                text = "Ходит: $currentPlayer",
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        // поле
        Column(
            modifier = Modifier
                .border(2.dp, Color.Gray, RoundedCornerShape(8.dp))
                .padding(8.dp)
        ) {
            for (i in 0..2) {
                Row {
                    for (j in 0..2) {
                        val cellValue = board[i][j]
                        Button(
                            onClick = {
                                if (cellValue.isEmpty() && !gameOver) {
                                    // Делаем ход
                                    val newBoard = board.map { it.clone() }.toTypedArray()
                                    newBoard[i][j] = currentPlayer
                                    board = newBoard

                                    // Проверяем победу
                                    if (checkWin(newBoard, currentPlayer)) {
                                        winner = currentPlayer
                                        gameOver = true
                                    } else if (isBoardFull(newBoard)) {
                                        gameOver = true
                                    } else {
                                        // Меняем игрока
                                        currentPlayer = if (currentPlayer == "X") "O" else "X"
                                    }
                                }
                            },
                            modifier = Modifier
                                .size(80.dp)
                                .padding(4.dp),
                            enabled = cellValue.isEmpty() && !gameOver
                        ) {
                            Text(
                                text = cellValue,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                // сброс
                board = Array(3) { Array(3) { "" } }
                currentPlayer = "X"
                gameOver = false
                winner = ""
            },
            modifier = Modifier
                .width(200.dp)
                .height(50.dp)
        ) {
            Text("Новая игра")
        }
    }
}

private fun checkWin(board: Array<Array<String>>, player: String): Boolean {
    // проверка строк
    for (i in 0..2) {
        if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
            return true
        }
    }

    // проверка столбцов
    for (j in 0..2) {
        if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
            return true
        }
    }

    // проверка диагоналей
    if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
        return true
    }
    if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
        return true
    }

    return false
}

private fun isBoardFull(board: Array<Array<String>>): Boolean {
    for (i in 0..2) {
        for (j in 0..2) {
            if (board[i][j].isEmpty()) {
                return false
            }
        }
    }
    return true
}

@Preview(showBackground = true)
@Composable
fun TicTacToePreview() {
    KrestikinolikiTheme {
        TicTacToeGame()
    }
}