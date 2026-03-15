package com.example.gesturecontrol
import android.content.Intent
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.abs

class MainActivity : AppCompatActivity() {

    private lateinit var gestureDetector: GestureDetector
    private lateinit var scaleGestureDetector: ScaleGestureDetector
    private lateinit var imageView: ImageView

    private var scaleFactor = 1.0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView)

        gestureDetector = GestureDetector(this, GestureListener())
        scaleGestureDetector = ScaleGestureDetector(this, ScaleListener())

        imageView.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            scaleGestureDetector.onTouchEvent(event)
            true
        }
    }

    // -------------------------
    // Gesture Detection
    // -------------------------

    inner class GestureListener : GestureDetector.SimpleOnGestureListener() {

        override fun onDoubleTap(e: MotionEvent): Boolean {
            Toast.makeText(this@MainActivity, "Double Tap Detected", Toast.LENGTH_SHORT).show()
            return true
        }

        override fun onFling(
            e1: MotionEvent?,
            e2: MotionEvent,
            velocityX: Float,
            velocityY: Float
        ): Boolean {

            val diffX = e2.x - e1!!.x

            if (abs(diffX) > 100) {

                if (diffX < 0) {
                    openNextScreen()
                } else {
                    Toast.makeText(this@MainActivity, "Swipe Right", Toast.LENGTH_SHORT).show()
                }

                return true
            }

            return false
        }
    }

    // -------------------------
    // Pinch Zoom
    // -------------------------

    inner class ScaleListener : ScaleGestureDetector.SimpleOnScaleGestureListener() {

        override fun onScale(detector: ScaleGestureDetector): Boolean {

            scaleFactor *= detector.scaleFactor
            scaleFactor = scaleFactor.coerceIn(0.5f, 3.0f)

            imageView.scaleX = scaleFactor
            imageView.scaleY = scaleFactor

            return true
        }
    }

    private fun openNextScreen() {
        val intent = Intent(this, SecondActivity::class.java)
        startActivity(intent)
    }
}