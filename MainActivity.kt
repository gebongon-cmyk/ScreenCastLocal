package com.screencastlocal

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val captureRequest = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val status = findViewById<TextView>(R.id.status)
        val start = findViewById<Button>(R.id.startButton)
        val stop = findViewById<Button>(R.id.stopButton)

        start.setOnClickListener {
            val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            startActivityForResult(manager.createScreenCaptureIntent(), captureRequest)
        }

        stop.setOnClickListener {
            status.text = "Трансляция остановлена"
            Toast.makeText(this, "Трансляция остановлена", Toast.LENGTH_SHORT).show()
        }
    }

    @Deprecated("Deprecated in Android API")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == captureRequest) {
            val status = findViewById<TextView>(R.id.status)
            if (resultCode == RESULT_OK && data != null) {
                status.text = "Доступ к экрану разрешён"
                Toast.makeText(
                    this,
                    "Захват экрана разрешён. Подключение к ТВ добавим следующим этапом.",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                status.text = "Доступ к экрану не разрешён"
            }
        }
    }
}
