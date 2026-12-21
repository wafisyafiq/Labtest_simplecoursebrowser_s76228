package my.edu.umt.simplecousebrowser

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.simplecousebrowser.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
