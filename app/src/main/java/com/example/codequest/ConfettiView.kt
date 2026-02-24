package com.example.codequest

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import java.util.*
import kotlin.collections.ArrayList

class ConfettiView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val paint = Paint().apply {
        isAntiAlias = true
    }

    private val random = Random()
    private val circles = ArrayList<Circle>()

    init {
        for (i in 0..80) {
            circles.add(Circle())
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        for (circle in circles) {
            paint.color = circle.color
            canvas.drawCircle(circle.x, circle.y, circle.radius, paint)

            circle.y += circle.speed

            if (circle.y > height) {
                circle.y = 0f
                circle.x = random.nextInt(width.coerceAtLeast(1)).toFloat()
            }
        }

        invalidate()
    }

    inner class Circle {
        var x = random.nextInt(1000).toFloat()
        var y = random.nextInt(1500).toFloat()
        var radius = random.nextInt(12).toFloat() + 6
        var speed = random.nextInt(6).toFloat() + 3

        var color = Color.rgb(
            random.nextInt(256),
            random.nextInt(256),
            random.nextInt(256)
        )
    }
}