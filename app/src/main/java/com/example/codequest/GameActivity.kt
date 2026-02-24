package com.example.codequest

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    private lateinit var tvQuestion: TextView
    private lateinit var btnOption1: Button
    private lateinit var btnOption2: Button
    private lateinit var btnOption3: Button
    private lateinit var btnOption4: Button
    private lateinit var tvProgress: TextView
    private lateinit var tvTimer: TextView

    private lateinit var questions: MutableList<Question>

    private var currentIndex = 0
    private var score = 0

    private var countDownTimer: CountDownTimer? = null
    private val timePerQuestion = 10000L // 10 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        tvQuestion = findViewById(R.id.tvQuestion)
        btnOption1 = findViewById(R.id.btnOption1)
        btnOption2 = findViewById(R.id.btnOption2)
        btnOption3 = findViewById(R.id.btnOption3)
        btnOption4 = findViewById(R.id.btnOption4)
        tvProgress = findViewById(R.id.tvProgress)
        tvTimer = findViewById(R.id.tvTimer)

        btnOption1.setOnClickListener { checkAnswer(1) }
        btnOption2.setOnClickListener { checkAnswer(2) }
        btnOption3.setOnClickListener { checkAnswer(3) }
        btnOption4.setOnClickListener { checkAnswer(4) }

        loadQuestions()
    }

    private fun loadQuestions() {

        val repo = QuestionRepository()

        repo.getQuestions { list ->

            if (list.isEmpty()) {
                Toast.makeText(this, "No questions found!", Toast.LENGTH_LONG).show()
                return@getQuestions
            }

            questions = list.shuffled().take(5).toMutableList()

            currentIndex = 0
            score = 0

            showQuestion()
        }
    }

    private fun showQuestion() {

        if (currentIndex >= questions.size) {
            openResult()
            return
        }

        val q = questions[currentIndex]

        tvQuestion.text = q.question
        btnOption1.text = q.option1
        btnOption2.text = q.option2
        btnOption3.text = q.option3
        btnOption4.text = q.option4

        tvProgress.text = "Question ${currentIndex + 1}/${questions.size}"

        setButtonsEnabled(true)
        resetButtonColors()

        startTimer()
    }

    private fun startTimer() {

        countDownTimer?.cancel()

        countDownTimer = object : CountDownTimer(timePerQuestion, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                tvTimer.text = "Time: $seconds"
            }

            override fun onFinish() {
                tvTimer.text = "Time: 0"
                handleTimeUp()
            }
        }.start()
    }

    private fun handleTimeUp() {

        setButtonsEnabled(false)

        val correct = questions[currentIndex].correctAnswer
        highlightCorrectAnswer(correct)

        tvQuestion.postDelayed({

            currentIndex++

            if (currentIndex >= questions.size) {
                openResult()
            } else {
                showQuestion()
            }

        }, 1000)
    }

    private fun checkAnswer(selected: Int) {

        countDownTimer?.cancel()

        val correct = questions[currentIndex].correctAnswer

        setButtonsEnabled(false)

        highlightCorrectAnswer(correct)

        if (selected != correct) {
            highlightWrongAnswer(selected)
        } else {
            score++
        }

        tvQuestion.postDelayed({

            currentIndex++

            if (currentIndex >= questions.size) {
                openResult()
            } else {
                showQuestion()
            }

        }, 1000)
    }

    private fun setButtonsEnabled(enabled: Boolean) {
        btnOption1.isEnabled = enabled
        btnOption2.isEnabled = enabled
        btnOption3.isEnabled = enabled
        btnOption4.isEnabled = enabled
    }

    private fun highlightCorrectAnswer(correct: Int) {
        when (correct) {
            1 -> btnOption1.setBackgroundColor(getColor(R.color.correctGreen))
            2 -> btnOption2.setBackgroundColor(getColor(R.color.correctGreen))
            3 -> btnOption3.setBackgroundColor(getColor(R.color.correctGreen))
            4 -> btnOption4.setBackgroundColor(getColor(R.color.correctGreen))
        }
    }

    private fun highlightWrongAnswer(selected: Int) {
        when (selected) {
            1 -> btnOption1.setBackgroundColor(getColor(R.color.wrongRed))
            2 -> btnOption2.setBackgroundColor(getColor(R.color.wrongRed))
            3 -> btnOption3.setBackgroundColor(getColor(R.color.wrongRed))
            4 -> btnOption4.setBackgroundColor(getColor(R.color.wrongRed))
        }
    }

    private fun resetButtonColors() {
        btnOption1.setBackgroundColor(getColor(R.color.defaultGray))
        btnOption2.setBackgroundColor(getColor(R.color.defaultGray))
        btnOption3.setBackgroundColor(getColor(R.color.defaultGray))
        btnOption4.setBackgroundColor(getColor(R.color.defaultGray))
    }

    private fun openResult() {

        countDownTimer?.cancel()

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("score", score)
        startActivity(intent)
        finish()
    }
}