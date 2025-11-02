package id.ac.polbeng.srinabiha.mediaplayerexample

import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import id.ac.polbeng.srinabiha.mediaplayerexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var mediaPlayer: MediaPlayer? = null
    private var pause = false
    private var position = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol Start
        binding.btnStart.setOnClickListener {
            if (pause) {
                mediaPlayer?.seekTo(position)
                mediaPlayer?.start()
                pause = false
            } else {
                if (mediaPlayer == null) {
                    mediaPlayer = MediaPlayer.create(applicationContext, R.raw.sound)
                    mediaPlayer?.setOnCompletionListener { stopPlayer() }
                }
                mediaPlayer?.start()
            }
        }

        // Tombol Pause
        binding.btnPause.setOnClickListener {
            if (mediaPlayer != null) {
                position = mediaPlayer!!.currentPosition
                mediaPlayer?.pause()
                pause = true
            }
        }

        // Tombol Stop
        binding.btnStop.setOnClickListener {
            stopPlayer()
        }
    }

    private fun stopPlayer() {
        if (mediaPlayer != null) {
            pause = false
            position = 0
            mediaPlayer?.release()
            mediaPlayer = null

            Snackbar.make(binding.root, "Media Player Released!", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onStop() {
        super.onStop()
        stopPlayer()
    }
}
